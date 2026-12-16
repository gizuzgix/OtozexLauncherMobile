<div align="center">

# 🟦 OtozexLauncher 🟦
# ![icon](app_mojo/src/main/res/drawable/ic_mojo_full.png)
**Мобільний лаунчер Minecraft: Java Edition для Android**
з переробленим головним екраном, списком збірок і вибором акаунта перед запуском.

[![Android CI](https://github.com/gizuzgix/OtozexLauncherMobile/actions/workflows/android.yml/badge.svg)](https://github.com/gizuzgix/OtozexLauncherMobile/actions)
[![Telegram](https://img.shields.io/badge/Telegram-OtozexLauncher-2CA5E0?logo=telegram&logoColor=white)](https://t.me/OtozexLauncher)
> *Лаунчер зараз лише в бета тестуванні тому можуть бути баги* 
</div>

---

## ✨ Що це

**OtozexLauncher** це форк [MojoLauncher](https://github.com/MojoLauncher/MojoLauncher), який, своєю чергою, базується на PojavLauncher. Він дозволяє грати в Minecraft: Java Edition на Android-пристроях, ставити Forge, Fabric та інші модлоадери, запускати `.jar`-інсталятори і налаштовувати власне керування.

Головна мета форку: зручніший інтерфейс, особливо на планшетах.

## 🔥 Відмінності від MojoLauncher

- 🧱 **Новий головний екран.** Ліворуч велике вікно зі збірками, праворуч кнопки Telegram, «Кастомне керування», «Виконати .jar», «Поділитися журналом» і «Відкрити папку гри».
- 📋 **Збірки одразу на екрані.** Не треба відкривати випадний список: тапнув по збірці, і вона вибрана.
- ➕ **Кнопка «+»** біля олівця для створення нової збірки.
- 👤 **Вибір акаунта перед запуском.** Після натискання «Грати» з'являється вікно з акаунтами (якщо їх більше одного).
- 🧹 Прибрана зайва нижня панель вибору версії, залишилась тільки кнопка «Грати».

## 📸 Скріншоти
![Головний екран](docs/screenshotes/main.png)
*Головний екран*
## 📥 Встановлення

1. Відкрий вкладку [**Actions**](https://github.com/gizuzgix/OtozexLauncherMobile/actions) і вибери останню зелену збірку.
2. У розділі **Artifacts** скачай `app-debug` (повна збірка).
3. Розпакуй zip і встанови `.apk` зсередини, а не сам архів.
4. Дозволь встановлення з невідомих джерел, якщо система попросить.
> Ну або встанови з релізів

> ⚠️ Це debug-збірки. Якщо Android пише «помилка аналізу пакета», перевір, що встановлюєш саме `.apk`, а не `.zip`.

## 🛠 Збірка з вихідного коду

```bash
git clone https://github.com/gizuzgix/OtozexLauncherMobile.git
cd OtozexLauncherMobile
./gradlew :app_mojo:assembleDebug
```

APK з'явиться в `app_mojo/build/outputs/apk/debug/`.

Збірка також автоматично запускається в GitHub Actions при кожному коміті.

## 🤝 Спільнота

- 💬 Telegram: [t.me/OtozexLauncher](https://t.me/OtozexLauncher)
- 🐛 Знайшов баг або маєш ідею? Відкрий [Issue](https://github.com/gizuzgix/OtozexLauncherMobile/issues).

## 🙏 Подяки

- [MojoLauncher](https://github.com/MojoLauncher/MojoLauncher) (artdeell), на якому базується цей форк
- [PojavLauncher](https://github.com/PojavLauncherTeam/PojavLauncher) та всі, хто стояв біля його витоків

## 📄 Ліцензія

Проєкт успадковує ліцензію оригінального лаунчера (див. файл [`LICENSE`](LICENSE)).

---

<div align="center">
<sub>Minecraft є торговою маркою Mojang Studios / Microsoft. Цей проєкт не пов'язаний з Mojang чи Microsoft.</sub>
</div>