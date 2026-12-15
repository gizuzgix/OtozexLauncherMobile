package git.artdeell.mojo.fragments;

import static git.artdeell.mojo.Tools.openPath;
import static git.artdeell.mojo.Tools.shareLog;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.kdt.mcgui.ProgressLayout;
import com.kdt.mcgui.mcVersionSpinner;

import git.artdeell.mojo.CustomControlsActivity;
import git.artdeell.mojo.R;
import git.artdeell.mojo.Tools;
import git.artdeell.mojo.contracts.OpenDocumentWithExtension;
import git.artdeell.mojo.extra.ExtraConstants;
import git.artdeell.mojo.extra.ExtraCore;
import git.artdeell.mojo.instances.Instance;
import git.artdeell.mojo.instances.Instances;
import git.artdeell.mojo.utils.FileUtils;

import java.io.File;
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
        mPlayButton.setOnClickListener(v -> ExtraCore.setValue(ExtraConstants.LAUNCH_GAME, true));
        mShareLogsButton.setOnClickListener(v -> shareLog(requireContext()));
        mOpenDirectoryButton.setOnClickListener(v -> openGameDirectory(v.getContext()));

        ListView mVersionListView = view.findViewById(R.id.version_scroll_list);
        if (mVersionListView != null && mVersionSpinner != null) {
            List<String> items = new ArrayList<>();
            if (mVersionSpinner instanceof TextView) {
                CharSequence spinnerText = ((TextView) mVersionSpinner).getText();
                if (spinnerText != null && spinnerText.length() > 0) {
                    items.add(spinnerText.toString());
                }
            }
            Instance selected = Instances.loadSelectedInstance();
            if (items.isEmpty() && selected != null) {
                items.add(selected.toString());
            }

            ArrayAdapter<String> listAdapter = new ArrayAdapter<>(
                    requireContext(),
                    android.R.layout.simple_list_item_1,
                    items
            );
            mVersionListView.setAdapter(listAdapter);

            mVersionListView.setOnItemClickListener((parent, itemView, position, id) ->
                    mVersionSpinner.performClick());
        }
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