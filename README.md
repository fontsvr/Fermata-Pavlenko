## !!!Be aware of scam!!! The sites like https :// fermata-auto . com  are 100% scam. This app is free and opensource!


## Fermata Media Player
[![Download the latest APK](https://img.shields.io/github/v/release/AndreyPavlenko/Fermata?label=Download%20APK&logo=github&style=for-the-badge)](https://github.com/AndreyPavlenko/Fermata/releases/latest)

## About
Fermata Media Player is a free, open source audio, video and TV player with a simple and intuitive interface. It is focused on playing media files organized in folders and playlists.

Supported features:

* Play media files organized in folders
* IPTV addon with support for XMLTV EPG and Catchup
* Remembers the last played track and position for each folder
* Support for favorites and playlists
* Support for CUE and M3U playlists
* Support for bookmarks
* Audio effects: Equalizer, Bass/Volume Boost and Virtualizer
* Configure audio effects for individual tracks and folders
* Configure playback speed for individual tracks and folders
* Customizable titles and subtitles
* Support for Android Auto
* Support for Android TV
* Show favorites and playlists on Android TV home screen
* Pluggable media engines: MediaPlayer, ExoPlayer and VLC
* Video player with support for subtitles and audio streams (VLC Engine only)

## Fermata-Pavlenko by FontsVR

This edition of Andrey Pavlenko's Fermata Media Player adds a Morphe YouTube shortcut, broader Catalan localization, and controls for how videos fit the screen.

### Morphe YouTube

Install Morphe YouTube separately on your phone. In Fermata, open **Settings → Addons → YouTube**. [Morphe official site](https://morphe.software/)

* **Open Morphe YouTube from the YouTube button** makes a press on Fermata's YouTube button launch Morphe on your phone. If Morphe is unavailable, Fermata opens its built-in player. Android Auto and Android TV use the built-in player.
* **Check Morphe YouTube** shows whether Morphe YouTube is installed.
* Morphe YouTube uses MicroG-RE for Google account sign-in. [MicroG-RE downloads](https://github.com/MorpheApp/MicroG-RE/releases)

The shortcut was inspired by the [Fermata × Morphe YouTube project by BigJoys](https://github.com/BigJoys/Fermata-x-Morphe-Youtube).

### Catalan and video display

* **Catalan interface.** Catalan translations cover the main app and the built-in web and YouTube add-ons, including their settings and playback controls.
* **Video scaling.** Choose how a video fits your screen. On a phone, long-press a local video to show the scaling control, or pinch to switch between fitting and filling the screen. The built-in YouTube player also offers scaling controls in fullscreen when using Fermata's playback controls.

## Building the project
* Download and install the latest Android SDK or Android Studio from https://developer.android.com/studio/
* Set the environment variable ANDROID_SDK_ROOT pointing to the SDK directory
```bash
export ANDROID_SDK_ROOT=<path to android SDK>
```

### Clone the repository
```bash
git clone --recurse-submodules https://github.com/AndreyPavlenko/Fermata.git
cd Fermata
```

### Build AAB
```bash
./gradlew bundleAutoRelease -PAPP_ID_SFX=.type.your.pkg.sfx.here
find $PWD -name *.aab
```

### Build APK
```bash
./gradlew bundleAutoRelease -PAPP_ID_SFX=.type.your.pkg.sfx.here
find $PWD -name *.apk
```

### Building in docker
```bash
docker run -ti --name Fermata andreypavlenko/fermata
```
Enter the requested key alias and password, when prompted.
Build the required package using the above commands.
To copy the built package to the host machine, open a new terminal and run:
```bash
docker cp Fermata:/home/mobiledevops/Fermata/fermata/build/outputs/bundle/autoRelease/ .
```


## Donation
If you like the application, please consider making a donation:

[PayPal](https://www.paypal.com/donate/?hosted_button_id=NP5Q3YDSCJ98N)

[CloudTips](https://pay.cloudtips.ru/p/a03a73da)

[Yandex Money](https://money.yandex.ru/to/410014661137336)
