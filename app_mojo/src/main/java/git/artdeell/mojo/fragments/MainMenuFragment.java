package git.artdeell.mojo.fragments;

import static git.artdeell.mojo.Tools.openPath;
import static git.artdeell.mojo.Tools.shareLog;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;

import com.kdt.mcgui.ProgressLayout;
import com.kdt.mcgui.mcVersionSpinner;

import git.artdeell.mojo.CustomControlsActivity;
import git.artdeell.mojo.MojoApplication;
import git.artdeell.mojo.R;
import git.artdeell.mojo.Tools;
import git.artdeell.mojo.authenticator.accounts.Account;
import git.artdeell.mojo.authenticator.accounts.Accounts;
import git.artdeell.mojo.contracts.OpenDocumentWithExtension;
import git.artdeell.mojo.extra.ExtraConstants;
import git.artdeell.mojo.extra.ExtraCore;
import git.artdeell.mojo.instances.Instance;
import git.artdeell.mojo.instances.Instances;
import git.artdeell.mojo.utils.FileUtils;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class MainMenuFragment extends Fragment {
    public static final String TAG = "MainMenuFragment";
    private static final String TELEGRAM_URL = "https://t.me/OtozexLauncher";

    private mcVersionSpinner mVersionSpinner;

    private final ActivityResultLauncher<Object> mModInstallerLauncher =
            registerForActivityResult(new OpenDocumentWithExtension("jar"), data -> {
                if (data != null) {
                    Tools.launchModInstaller(requireContext(), data);
                }
            });

    public MainMenuFragment() {
        super(R.layout.fragment_launcher);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        Button mTelegramButton = view.findViewById(R.id.social_media_button);
        Button mCustomControlButton = view.findViewById(R.id.custom_control_button);
        Button mInstallJarButton = view.findViewById(R.id.install_jar_button);
        Button mShareLogsButton = view.findViewById(R.id.share_logs_button);
        Button mOpenDirectoryButton = view.findViewById(R.id.open_files_button);
        Button mPlayButton = view.findViewById(R.id.play_button);
        ImageButton mEditProfileButton = view.findViewById(R.id.edit_profile_button);

        mVersionSpinner = view.findViewById(R.id.mc_version_spinner);

        mTelegramButton.setOnClickListener(v -> Tools.openURL(requireActivity(), TELEGRAM_URL));
        mCustomControlButton.setOnClickListener(v ->
                startActivity(new Intent(requireContext(), CustomControlsActivity.class)));
        mInstallJarButton.setOnClickListener(v -> runInstallerWithConfirmation());
        mEditProfileButton.setOnClickListener(v -> mVersionSpinner.openProfileEditor(requireActivity()));
        mPlayButton.setOnClickListener(v -> onPlayClicked());
        mShareLogsButton.setOnClickListener(v -> shareLog(requireContext()));
        mOpenDirectoryButton.setOnClickListener(v -> openGameDirectory(v.getContext()));

        // The builds list inside the square: filled by the spinner (instances only, tap = select)
        ListView mVersionListView = view.findViewById(R.id.version_scroll_list);
        if (mVersionListView != null && mVersionSpinner != null) {
            mVersionSpinner.bindInlineList(mVersionListView);
        }
    }

    /** Ask which account to use right before launching the game */
    private void onPlayClicked() {
        MojoApplication.sExecutorService.execute(() -> {
            try {
                final Accounts accounts = Accounts.load();
                Tools.runOnUiThread(() -> showAccountPicker(accounts));
            } catch (IOException e) {
                Tools.runOnUiThread(this::launchGame);
            }
        });
    }

    private void showAccountPicker(Accounts accounts) {
        if (!isAdded()) return;

        final List<Account> list = new ArrayList<>(accounts.accounts);
        // With 0 or 1 account there is nothing to choose from
        if (list.size() <= 1) {
            launchGame();
            return;
        }

        String[] names = new String[list.size()];
        for (int i = 0; i < names.length; i++) {
            names[i] = list.get(i).username;
        }

        new AlertDialog.Builder(requireContext())
                .setTitle("Оберіть акаунт")
                .setItems(names, (dialog, which) -> {
                    Accounts.setCurrent(list.get(which));
                    ExtraCore.setValue(ExtraConstants.REFRESH_ACCOUNT_SPINNER, true);
                    launchGame();
                })
                .setNegativeButton(android.R.string.cancel, null)
                .show();
    }

    private void launchGame() {
        ExtraCore.setValue(ExtraConstants.LAUNCH_GAME, true);
    }

    private void openGameDirectory(Context context) {
        Instance instance = Instances.loadSelectedInstance();
        if (instance == null) {
            Toast.makeText(context, R.string.no_instance, Toast.LENGTH_LONG).show();
            return;
        }

        File gameDirectory = instance.getGameDirectory();
        if (FileUtils.ensureDirectorySilently(gameDirectory)) {
            openPath(context, gameDirectory, false);
        } else {
            Toast.makeText(context, R.string.gamedir_open_failed, Toast.LENGTH_LONG).show();
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        ExtraCore.setValue(ExtraConstants.REFRESH_ACCOUNT_SPINNER, true);
    }

    private void runInstallerWithConfirmation() {
        if (!ProgressLayout.ensureNoOngoingTasks(requireContext())) {
            return;
        }
        mModInstallerLauncher.launch(null);
    }
}