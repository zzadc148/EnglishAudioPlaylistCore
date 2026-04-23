# English Audio Playlist Core

## 中文说明

这是一个基于 Kotlin、Jetpack Compose 和 Material 3 的 Android 本地音频播放应用。

应用会在启动时扫描 `app/src/main/assets/audio/` 目录，按文件名排序显示音频文件，并将“去掉扩展名后的文件名”作为前端列表标题。点击某一项后，会直接播放对应的内置音频。

### 包含内容

- 完整 Android 源码
- Gradle Wrapper
- Manifest 和基础资源文件
- 预留的 `assets/audio/` 目录

### 不包含内容

- `build` 构建产物
- IDE 元数据
- 与本机绑定的 `local.properties`
- 你本地自己的音频文件

### 支持的音频格式

- `mp3`
- `m4a`
- `wav`

### 如何添加自己的音频

1. 将音频文件放入 `app/src/main/assets/audio/`
2. 重新构建并重新安装应用
3. 应用在启动时和回到前台时会重新扫描目录
4. 列表按文件名排序显示

### 如何构建

Windows：

```powershell
.\gradlew.bat assembleDebug
```

macOS / Linux：

```bash
./gradlew assembleDebug
```

调试包输出位置：

`app/build/outputs/apk/debug/app-debug.apk`

### 说明

- 当前项目已经不再使用 `playlist.json`
- 因为音频文件位于 `assets/` 中，所以更新音频后需要重新打包并重新安装应用
- 前端显示文本直接来自文件名去掉扩展名后的结果

---

## English

This is an Android local audio player built with Kotlin, Jetpack Compose, and Material 3.

The app scans `app/src/main/assets/audio/` on startup, sorts audio files by filename, shows each filename without its extension in the UI, and plays the tapped bundled audio file directly from app assets.

### Included

- Complete Android source code
- Gradle Wrapper
- Manifest and base resources
- Placeholder `assets/audio/` directory

### Not Included

- `build` outputs
- IDE metadata
- Machine-specific `local.properties`
- Your local audio files

### Supported Audio Formats

- `mp3`
- `m4a`
- `wav`

### Add Your Own Audio

1. Put audio files into `app/src/main/assets/audio/`
2. Rebuild and reinstall the app
3. The app rescans the folder on launch and when returning to foreground
4. The list is sorted by filename

### Build

On Windows:

```powershell
.\gradlew.bat assembleDebug
```

On macOS or Linux:

```bash
./gradlew assembleDebug
```

Debug APK output:

`app/build/outputs/apk/debug/app-debug.apk`

### Notes

- This project no longer uses `playlist.json`
- Because audio files are stored in `assets/`, updates appear after rebuilding and reinstalling the app
- UI text is generated directly from the filename without the extension
