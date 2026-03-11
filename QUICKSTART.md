# 快速构建APK指南

## 📱 如何在手机上安装这个应用

由于本地环境没有Android开发工具，我们使用GitHub Actions来自动构建APK。

### 方法1: 使用GitHub Actions构建APK（推荐）

#### 第一步：创建GitHub仓库

1. 访问 https://github.com/new
2. 创建一个新仓库（例如：meeting-recorder）
3. 仓库设为公开或私有都可以

#### 第二步：上传项目文件

**选项A：通过网页界面**
1. 在创建仓库后，点击 "uploading an existing file"
2. 将 `MeetingRecorder` 文件夹中的所有文件上传（排除 `demo.html` 和 `README.md` 如果不需要）
3. 上传完成后点击 "Commit changes"

**选项B：使用Git命令**
```bash
cd MeetingRecorder
git init
git add .
git commit -m "Initial commit"
git branch -M main
git remote add origin https://github.com/你的用户名/meeting-recorder.git
git push -u origin main
```

#### 第三步：触发构建

1. 进入你的GitHub仓库
2. 点击 "Actions" 标签
3. 你会看到 "Build Android APK" 工作流
4. 点击 "Run workflow" 按钮
5. 选择分支（main）
6. 点击绿色 "Run workflow" 按钮

#### 第四步：下载APK

1. 等待构建完成（通常需要5-10分钟）
2. 在Actions页面，点击完成的构建任务
3. 在页面底部找到 "Artifacts" 部分
4. 下载 `MeetingRecorder-Debug` 文件
5. 解压下载的zip文件
6. 将 `app-debug.apk` 发送到你的手机

#### 第五步：在手机上安装

**方法A：通过USB传输**
1. 用USB连接手机和电脑
2. 将APK文件复制到手机
3. 在手机文件管理器中找到APK文件
4. 点击安装

**方法B：通过云存储**
1. 将APK上传到百度网盘、Google Drive等
2. 在手机上下载APK
3. 点击安装

**注意：**
- 首次安装需要允许"未知来源"的应用
- 在手机设置中找到 "安全" 或 "隐私" 设置
- 启用 "允许安装未知来源应用"

---

### 方法2: 使用在线构建服务

如果你不想使用GitHub，可以使用这些服务：

#### 1. Appcircle（最简单）
1. 访问：https://appcircle.io
2. 注册账户
3. 创建新项目
4. 将 `MeetingRecorder` 文件夹压缩为ZIP
5. 上传ZIP文件
6. 选择Android构建
7. 等待构建完成并下载APK

#### 2. Codemagic
1. 访问：https://codemagic.io
2. 注册账户
3. 连接GitHub仓库
4. 配置构建
5. 下载APK

---

### 方法3：本地构建（需要安装Android Studio）

如果你有Android Studio：

1. 下载安装 Android Studio：https://developer.android.com/studio
2. 打开Android Studio
3. 选择 "Open an Existing Project"
4. 选择 `MeetingRecorder` 文件夹
5. 等待Gradle同步完成
6. 点击菜单 `Build` > `Build Bundle(s) / APK(s)` > `Build APK(s)`
7. 构建完成后点击通知中的 "locate" 查找APK

---

## 🔧 构建时可能遇到的问题

### 问题1：构建失败
**解决方案：**
- 确保所有文件都已上传
- 检查GitHub Actions的错误日志
- 确认项目结构正确

### 问题2：无法安装APK
**解决方案：**
- 检查手机Android版本（需要Android 7.0+）
- 允许安装未知来源应用
- 尝试卸载旧版本再安装

### 问题3：应用无法录音
**解决方案：**
- 首次使用需要授予录音权限
- 在应用设置中检查权限
- 确保麦克风没有被其他应用占用

---

## 📋 应用功能说明

### 主要功能
1. **会议录音** - 高质量音频录制
2. **语音转文字** - 实时将语音转换为文字
3. **数据存储** - 自动保存会议记录
4. **播放管理** - 回放录音、编辑摘要

### 使用步骤
1. 输入会议标题
2. 点击"开始录音"
3. 点击"开始转写"（会话中）
4. 点击"保存会议"
5. 在列表中查看和管理会议

---

## 🆘 需要帮助？

如果遇到任何问题：
1. 检查GitHub Actions的构建日志
2. 确认手机Android版本 >= 7.0
3. 尝试使用不同的构建方式

---

## ⚠️ 注意事项

- Debug版APK仅用于测试
- 如需正式发布，需要使用release密钥签名
- 语音转文字功能需要网络连接
- 应用需要录音和存储权限

---

## 🎉 快速链接

- **GitHub仓库创建**: https://github.com/new
- **GitHub Actions文档**: https://docs.github.com/en/actions
- **Android Studio下载**: https://developer.android.com/studio
- **Appcircle**: https://appcircle.io
- **Codemagic**: https://codemagic.io
