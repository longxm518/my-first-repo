@echo off
REM 会议录音应用 - GitHub推送脚本（Windows版本）
REM 使用方法：
REM 1. 确保已安装git
REM 2. 先在GitHub上创建一个新仓库
REM 3. 修改下面的GITHUB_REPO_URL为你的仓库地址
REM 4. 双击运行这个批处理文件

echo ==========================================
echo   会议录音应用 - GitHub推送脚本
echo ==========================================
echo.

REM 配置你的GitHub仓库地址
REM 请将下面的地址改为你的实际仓库地址
set GITHUB_REPO_URL=https://github.com/你的用户名/meeting-recorder.git

REM 检查git是否安装
where git >nul 2>&1
if %errorlevel% neq 0 (
    echo X 错误：git未安装
    echo 请先安装git：
    echo   下载 https://git-scm.com/download/win
    pause
    exit /b 1
)

echo OK Git已安装
echo.

REM 初始化git仓库（如果还没有）
if not exist ".git" (
    echo 📦 初始化Git仓库...
    git init
)

REM 检查是否已配置远程仓库
git remote get-url origin >nul 2>&1
if %errorlevel% equ 0 (
    echo 🔗 已配置远程仓库
    for /f "delims=" %%i in ('git remote get-url origin') do set CURRENT_URL=%%i
    echo    当前地址：%CURRENT_URL%
    set /p change_url="是否要修改远程仓库地址？^(y/n^): "
    if /i "%change_url%"=="y" (
        git remote set-url origin "%GITHUB_REPO_URL%"
        echo OK 远程仓库地址已更新
    )
) else (
    echo 🔗 添加远程仓库...
    git remote add origin "%GITHUB_REPO_URL%"
)

echo.

REM 添加所有文件
echo 📄 添加文件到暂存区...
git add .

echo.
echo 💬 请输入提交信息（直接回车使用默认信息）：
set /p commit_msg=
if "%commit_msg%"=="" set commit_msg=Initial commit - Meeting Recorder App

REM 提交更改
echo 📝 提交更改: %commit_msg%
git commit -m "%commit_msg%"

echo.

REM 推送到GitHub
echo 🚀 推送到GitHub...
echo 如果提示输入用户名和密码/Token，请输入你的GitHub凭据
echo.

git branch -M main
git push -u origin main

if %errorlevel% neq 0 (
    echo.
    echo X 推送失败，请检查网络连接和仓库地址
    echo.
    echo 可能的原因：
    echo 1. 仓库地址不正确
    echo 2. 网络连接问题
    echo 3. GitHub账户权限问题
    echo 4. 需要使用Personal Access Token而非密码
    echo.
    echo 如何创建Personal Access Token：
    echo 1. 访问 https://github.com/settings/tokens
    echo 2. 点击 "Generate new token" ^> "Generate new token ^(classic^)"
    echo 3. 选择 "repo" 权限
    echo 4. 生成后复制token
    echo 5. 在推送时使用token作为密码
    pause
    exit /b 1
)

echo.
echo ==========================================
echo   推送完成！
echo ==========================================
echo.
echo 下一步：
echo 1. 访问你的GitHub仓库
echo 2. 点击 "Actions" 标签
echo 3. 点击 "Build Android APK" 工作流
echo 4. 点击 "Run workflow" 按钮
echo 5. 等待构建完成并下载APK
echo.
echo 提示：构建通常需要5-10分钟
echo ==========================================
pause
