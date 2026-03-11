# 会议录音应用 (Meeting Recorder)

一个功能完整的Android会议录音应用，支持录音、语音转文字和数据存储。

## 功能特性

### 1. 会议录音
- 使用MediaRecorder API实现高质量音频录制
- 支持开始、停止录音
- 自动保存录音文件到应用专用目录

### 2. 语音转文字
- 集成Google Speech Recognition API
- 实时语音转文字
- 支持中文语音识别
- 自动整理和显示转写文本

### 3. 数据整理与存储
- 使用Room Database存储会议数据
- 支持SQLite本地数据库
- 存储内容包括：
  - 会议标题
  - 录音时间
  - 录音文件路径
  - 转写文本
  - 会议时长
  - 会议摘要（可编辑）

### 4. 用户界面
- 简洁直观的Material Design界面
- 会议列表展示
- 播放/暂停录音
- 查看会议详情
- 编辑会议摘要
- 删除会议记录

## 技术栈

- **语言**: Kotlin
- **最小SDK版本**: 24 (Android 7.0)
- **目标SDK版本**: 34 (Android 14)

### 主要库
- Android Jetpack (Room, ViewModel, LiveData)
- Material Components
- Kotlin Coroutines
- EasyPermissions (权限管理)

## 项目结构

```
MeetingRecorder/
├── app/
│   ├── src/
│   │   └── main/
│   │       ├── java/com/example/meetingrecorder/
│   │       │   ├── MainActivity.kt              # 主界面
│   │       │   ├── AudioRecorder.kt             # 录音功能
│   │       │   ├── SpeechTranscriber.kt         # 语音转文字
│   │       │   ├── Meeting.kt                   # 会议数据实体
│   │       │   ├── MeetingDao.kt                # 数据访问对象
│   │       │   ├── MeetingDatabase.kt           # Room数据库
│   │       │   └── MeetingRepository.kt         # 仓库层
│   │       ├── res/
│   │       │   ├── layout/
│   │       │   │   ├── activity_main.xml
│   │       │   │   └── item_meeting.xml
│   │       │   └── values/
│   │       │       ├── strings.xml
│   │       │       ├── colors.xml
│   │       │       └── themes.xml
│   │       └── AndroidManifest.xml
│   ├── build.gradle
│   └── proguard-rules.pro
├── build.gradle
├── settings.gradle
└── gradle.properties
```

## 使用说明

### 录音流程
1. 输入会议标题
2. 点击"开始录音"按钮
3. 讲话录音
4. 点击"停止录音"按钮结束录音

### 语音转文字
1. 点击"开始转写"按钮
2. 对着麦克风说话
3. 系统会实时将语音转换为文字
4. 点击"停止转写"结束

### 保存会议
1. 录音和转写完成后，点击"保存会议"按钮
2. 会议将被保存到本地数据库
3. 可在下方会议列表中查看

### 管理会议
- **查看详情**: 点击会议卡片查看完整内容
- **播放录音**: 点击播放按钮播放会议录音
- **编辑摘要**: 在详情页面点击"编辑摘要"
- **删除会议**: 点击删除按钮删除会议记录

## 权限要求

应用需要以下权限：
- `RECORD_AUDIO` - 录制音频
- `WRITE_EXTERNAL_STORAGE` - 写入外部存储
- `READ_EXTERNAL_STORAGE` - 读取外部存储
- `POST_NOTIFICATIONS` - 发送通知

## 构建和安装

### 使用Android Studio
1. 用Android Studio打开项目
2. 等待Gradle同步完成
3. 点击运行按钮或使用快捷键 `Shift + F10`

### 使用命令行
```bash
# 构建Debug版本
./gradlew assembleDebug

# 安装到设备
adb install app/build/outputs/apk/debug/app-debug.apk
```

## 注意事项

1. **网络连接**: 语音转文字功能需要网络连接
2. **存储空间**: 确保设备有足够的存储空间
3. **权限授权**: 首次使用时需要授予录音和存储权限
4. **设备兼容性**: 需要支持麦克风和Google语音识别的设备

## 后续改进建议

- [ ] 添加录音音量可视化
- [ ] 支持导出为文本文件
- [ ] 添加会议分类和标签功能
- [ ] 支持云存储同步
- [ ] 添加会议搜索功能
- [ ] 支持多语言语音识别
- [ ] 添加会议统计和分析功能

## 许可证

本项目仅供学习和研究使用。
