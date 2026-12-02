#  Mercury Converter for Android

![Android](https://img.shields.io/badge/Android-3DDC84?style=for-the-badge&logo=android&logoColor=white)
![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![YT-DLP](https://img.shields.io/badge/yt--dlp-Nightly-red?style=for-the-badge)
![Status](https://img.shields.io/badge/Status-Completed-success?style=for-the-badge)

Mercury Converter is a powerful, native Android application designed to download and convert YouTube videos to MP3 format directly on your device.

It uses **yt-dlp** (Nightly builds) and **FFmpeg** to bypass modern YouTube restrictions (HTTP 403 / PO Token errors) and ensure high-quality audio extraction.

---

##  Download & Installation:

You can download the latest APK from the Releases page:

[**Download Latest APK (v1.3.2)**](https://github.com/TC-Mercury/MP3_Converter_for_Android/releases/download/v1.3.2/MercuryConverter_v_1_3_2.apk)

1.  Download `MercuryConverter.apk`.
2.  Allow installation from unknown sources.
3.  Enjoy your music!
   
---

## Screenshots

<p align="center">A side-by-side comparison of the new centered UI across themes and core states.</p>

<table align="center" width="100%">
  <thead>
    <tr>
      <th align="center" width="50%"><b>Light Mode</b></th>
      <th align="center" width="50%"><b>Dark Mode</b></th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td align="center">
        <img width="260" alt="Link Entered (Light)" src="https://github.com/user-attachments/assets/26123d9e-00cc-4cf0-a1e3-f6dfa0648abc" />
        <br/><em><b>Ready:</b> Valid YouTube URL entered.</em>
      </td>
      <td align="center">
        <img width="260" alt="Link Entered (Dark)" src="https://github.com/user-attachments/assets/f72c6e8f-ea04-4a54-99e3-72db96892309" />
        <br/><em><b>Ready:</b> Valid YouTube URL entered.</em>
      </td>
    </tr>
    <tr>
      <td align="center">
        <img width="260" alt="Active Download (Light)" src="https://github.com/user-attachments/assets/780baf65-2a77-41d5-b1d0-cf9017997319" />
        <br/><em><b>In Progress:</b> Active converting state.</em>
      </td>
      <td align="center">
        <img width="260" alt="Active Download (Dark)" src="https://github.com/user-attachments/assets/b11eaa64-e550-48bc-8f64-8c76af5a580c" />
        <br/><em><b>In Progress:</b> Active converting state.</em>
      </td>
    </tr>
    <tr>
      <td align="center">
        <img width="260" alt="Download History (Light)" src="https://github.com/user-attachments/assets/d66c6539-1430-4093-a863-389449a8a68b" />
        <br/><em><b>History:</b> Bottom Sheet panel.</em>
      </td>
      <td align="center">
        <img width="260" alt="Download History (Dark)" src="https://github.com/user-attachments/assets/87efc015-9257-4206-b110-7ad70e1dfab0" />
        <br/><em><b>History:</b> Bottom Sheet panel.</em>
      </td>
    </tr>
    <tr>
      <td align="center">
        <img width="260" alt="Native Share (Light)" src="https://github.com/user-attachments/assets/8e2c463e-09d0-482b-86c8-f4c50283d436" />
        <br/><em><b>Integration:</b> Native Android Share Sheet.</em>
      </td>
      <td align="center">
        <img width="260" alt="Native Share (Dark)" src="https://github.com/user-attachments/assets/11702b1b-b572-47ec-ac5c-52a09ea4e2b7" />
        <br/><em><b>Integration:</b> Native Android Share Sheet.</em>
      </td>
    </tr>
  </tbody>
</table>

##  Features:

* **Native Share Integration:** Send videos directly from the YouTube app (or any browser) to Mercury via Android's native "Share" menu. The app automatically catches the intent, extracts the clean URL using Smart Auto-Paste, and prepares it for download.
* **MP3 Conversion:** Automatically extracts audio and converts it to high-quality MP3 using a native FFmpeg binary.
* **Anti-Bot Bypass:** Uses the `_NIGHTLY` update channel and client emulation (`android_testsuite`) to bypass YouTube's latest "PO Token" and bot protections.
* **Download History:** A local SQLite database securely saves your past downloads. Easily access your history via a sleek, interactive bottom sheet panel.
* **Smart Auto-Paste:** Tap any previously downloaded song from your history to instantly paste its URL into the main download bar.
* **Dark/Light Mode:** Full dynamic theme support that adapts to your system preferences, featuring a custom, eye-friendly "Mercury" color palette.
* **Modern UI:** A centered, clean, and responsive interface designed for maximum ease of use.
* **Multi-Language:** Full support for **English** 🇺🇸 and **Turkish** 🇹🇷 (Auto-detects system language).
* **Easy Access:** Saves files directly to the public `Downloads/MercuryFile` directory.
* **Auto-Update:** Checks and updates the internal yt-dlp engine on launch to keep up with YouTube changes.

---

##  Technical Details:

This project solves several complex challenges in Android development:

* **Intent Handling & Regex Extraction:** Integrates deeply with Android's Share Sheet (`ACTION_SEND`) and utilizes custom regex to strip away unnecessary text (like video titles) from shared payloads, ensuring `yt-dlp` receives a 100% clean URL.
* **Manual FFmpeg Detection:** Implements a custom detective logic to find the `libffmpeg.so` binary across `nativeLibraryDir`, `filesDir`, and `dataDir` to prevent "FFmpeg not found" errors on different Android versions.
* **Engine Management:** Updates `yt-dlp` to the latest nightly build dynamically.
* **Scoped Storage:** Compliant with Android 11+ storage policies, writing to the public Downloads collection.

### Libraries Used:
* [youtubedl-android](https://github.com/JunkFood02/youtubedl-android) (JunkFood02 Fork)
* [FFmpeg-Android](https://github.com/JunkFood02/youtubedl-android)

## Developer Notes:

### Important: Emulator Support & APK Size
This project utilizes `ffmpeg` and `youtubedl` native libraries, which are quite large. To keep the production APK size as optimized as possible (~150MB instead of ~300MB), **x86 architecture (Android Emulator)** is excluded by default in `build.gradle`.

**The app will NOT run on standard Android Emulators out of the box.**

If you need to debug on an emulator:
1. Open `app/build.gradle`.
2. Locate the `ndk` block inside `defaultConfig`.
3. Uncomment `abiFilters.add("x86")` row.
```gradle
ndk {
....
    //abiFilters.add("x86")
}
```
---

## Disclaimer

This project is for **educational and personal use only**.
The developer does not endorse the downloading of copyrighted materials without permission. Please respect YouTube's Terms of Service.

---

**Developed with determination by [TC__Mercury]**
