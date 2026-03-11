# 📱 会议录音应用 - 安装指南

## 🎯 快速在手机上安装APK

### 最简单的方法（3步搞定）

#### 步骤1：在GitHub创建仓库（2分钟）
1. 访问 https://github.com/new
2. 输入仓库名（如：meeting-recorder）
3. 点击 "Create repository"

#### 步骤2：推送代码（3分钟）
**Windows用户：**
1. 双击运行 `push_to_github.bat`
2. 按提示输入你的GitHub仓库地址
3. 等待推送完成

**Mac/Linux用户：**
1. 运行 `bash push_to_github.sh`
2. 按提示操作

#### 步骤3：构建和下载APK（10分钟）
1. 进入你的GitHub仓库
2. 点击 "Actions" 标签
3. 找到 "Build Android APK" 工作流
4. 点击 "Run workflow" 绿色按钮
5. 等待5-10分钟
6. 下载 `MeetingRecorder-Debug.zip`
7. 解压得到 `app-debug.apk`
8. 发送到手机并安装

---

## 📋 详细说明

### 为什么需要GitHub Actions？
- 本地环境没有Android开发工具
- GitHub Actions提供免费的云构建服务
- 自动构建，无需配置环境
- 每次代码更新都会重新构建

### 需要什么？
- ✅ GitHub账户（免费注册）
- ✅ 互联网连接
- ✅ Android手机（Android 7.0+）
- ✅ Git（可选，有网页上传功能）

### 不需要什么？
- ❌ 安装Android Studio
- ❌ 安装Android SDK
- ❌ 配置开发环境

---

## 🔧 其他安装方法

### 方法2：使用Appcircle（无需GitHub）

1. 访问 https://appcircle.io
2. 注册账户
3. 创建新项目
4. 将 `MeetingRecorder` 文件夹压缩为ZIP
5. 上传ZIP文件
6. 选择Android构建
7. 下载APK

### 方法3：本地构建（需要Android Studio）

1. 下载安装Android Studio
2. 打开项目
3. 点击 `Build` > `Build APK(s)`
4. 等待构建完成
5. 在手机上安装

---

## 📱 在手机上安装APK

### 方法1：通过USB传输
1. 用USB连接手机和电脑
2. 将 `app-debug.apk` 复制到手机
3. 在手机文件管理器中找到APK
4. 点击安装

### 方法2：通过云存储
1. 上传APK到百度网盘/Google Drive
2. 在手机上下载
3. 点击安装

### 方法3：通过AirDrop/MiDrop
1. 在电脑上使用文件传输应用
2. 发送APK到手机
3. 点击安装

### ⚠️ 重要提示
首次安装需要：
- 在手机设置中启用"允许安装未知来源应用"
- 在"安全"或"隐私"设置中找到该选项

---

## 🎮 应用功能

### 主要功能
- 🎤 会议录音
- 🎙️ 语音转文字
- 💾 自动保存
- ▶️ 播放录音
- ✏️ 编辑摘要
- 🗑️ 删除记录

### 使用步骤
1. 输入会议标题
2. 点击"开始录音"
3. 点击"开始转写"
4. 点击"保存会议"
5. 在列表中查看和管理

---

## ❓ 常见问题

### Q1: 构建失败怎么办？
A: 检查GitHub Actions的错误日志，通常是因为网络问题或配置错误。

### Q2: 无法安装APK？
A:
- 确认手机Android版本 >= 7.0
- 允许安装未知来源应用
- 尝试卸载旧版本再安装

### Q3: 应用无法录音？
A:
- 首次使用需要授予录音权限
- 检查麦克风权限设置
- 确保麦克风没有被其他应用占用

### Q4: 语音转文字不工作？
A:
- 需要网络连接
- 检查网络设置
- 确保Google语音识别服务可用

### Q5: 没有GitHub账户怎么办？
A:
- 注册GitHub账户是免费的
- 或者使用Appcircle等其他在线构建服务

---

## 🔗 快速链接

- **创建GitHub仓库**: https://github.com/new
- **GitHub Actions文档**: https://docs.github.com/en/actions
- **Appcircle**: https://appcircle.io
- **Android Studio下载**: https://developer.android.com/studio

---

## 📞 需要帮助？

如果遇到问题：
1. 查看 `QUICKSTART.md` 获取详细步骤
2. 检查GitHub Actions的构建日志
3. 尝试不同的构建方法
4. 确认手机系统和应用兼容性

---

## ✅ 检查清单

开始前请确认：
- [ ] 有GitHub账户
- [ ] 有Android手机（Android 7.0+）
- [ ] 有互联网连接
- [ ] 已准备好安装APK到手机

---

## 🎉 开始使用

现在就按照上面的步骤开始吧！

1. 创建GitHub仓库 →
2. 推送代码 →
3. 构建APK →
4. 安装到手机 →
5. 开始录音！ 🎤

祝您使用愉快！ 🚀
