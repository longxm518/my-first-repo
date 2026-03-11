# 在线构建Android APK

由于本地环境没有安装Android开发工具，您可以使用以下在线服务来构建APK：

## 推荐的在线构建平台

### 1. GitHub + GitHub Actions（最推荐）
- 将项目推送到GitHub
- 配置GitHub Actions自动构建APK
- 每次提交自动生成可下载的APK

### 2. Appcircle (https://appcircle.io)
- 免费支持Android构建
- 简单的拖放式界面
- 无需配置即可使用

### 3. Codemagic (https://codemagic.io)
- 免费计划可用
- 支持GitHub/GitLab集成
- 自动化构建流程

### 4. Buildozer (在线版)
- 专为简单项目设计
- 快速构建APK

## 使用Appcircle构建（最简单）

### 步骤：
1. 访问 https://appcircle.io
2. 注册/登录账户
3. 创建新项目
4. 将 `MeetingRecorder` 文件夹压缩为zip文件
5. 上传zip文件
6. 选择Android构建配置
7. 点击"Build"按钮
8. 等待构建完成后下载APK

## 使用GitHub Actions构建

### 步骤：
1. 在GitHub上创建新仓库
2. 将项目文件推送到仓库
3. 在仓库中创建 `.github/workflows/build.yml`：

```yaml
name: Build Android APK

on:
  push:
    branches: [ main ]
  workflow_dispatch:

jobs:
  build:
    runs-on: ubuntu-latest

    steps:
    - uses: actions/checkout@v3

    - name: Set up JDK 17
      uses: actions/setup-java@v3
      with:
        java-version: '17'
        distribution: 'temurin'

    - name: Grant execute permission for gradlew
      run: chmod +x gradlew

    - name: Build with Gradle
      run: ./gradlew assembleDebug

    - name: Upload APK
      uses: actions/upload-artifact@v3
      with:
        name: app-debug
        path: app/build/outputs/apk/debug/app-debug.apk
```

4. 推送代码，GitHub Actions会自动构建
5. 在Actions页面下载生成的APK

## 快速构建命令

如果您想尝试本地构建（需要安装Android SDK）：

```bash
# 下载Android命令行工具
wget https://dl.google.com/android/repository/commandlinetools-linux-9477386_latest.zip

# 或者使用Homebrew (Mac)
brew install --cask android-studio

# 或使用Chocolatey (Windows)
choco install androidstudio

# 构建APK
cd MeetingRecorder
./gradlew assembleDebug

# 安装到设备
adb install app/build/outputs/apk/debug/app-debug.apk
```

## 注意事项

- APK构建需要签名，使用debug密钥即可用于测试
- 上线应用需要使用release密钥签名
- 首次构建可能需要5-10分钟
- 某些服务对免费构建次数有限制

## 推荐方案

**最简单快速的方式**：使用Appcircle，只需上传项目文件即可生成APK，无需配置。

**最可靠的方式**：使用GitHub + GitHub Actions，代码管理和构建一体化，方便维护。
