#!/bin/bash

# 快速将项目推送到GitHub的脚本
# 使用方法：
# 1. 确保已安装git
# 2. 先在GitHub上创建一个新仓库
# 3. 修改下面的GITHUB_REPO_URL为你的仓库地址
# 4. 运行这个脚本：bash push_to_github.sh

echo "=========================================="
echo "  会议录音应用 - GitHub推送脚本"
echo "=========================================="
echo ""

# 配置你的GitHub仓库地址
# 请将下面的地址改为你的实际仓库地址
GITHUB_REPO_URL="https://github.com/你的用户名/meeting-recorder.git"

# 检查git是否安装
if ! command -v git &> /dev/null; then
    echo "❌ 错误：git未安装"
    echo "请先安装git："
    echo "  Windows: 下载 https://git-scm.com/download/win"
    echo "  Mac: brew install git"
    echo "  Linux: sudo apt-get install git"
    exit 1
fi

echo "✅ Git已安装"
echo ""

# 初始化git仓库（如果还没有）
if [ ! -d ".git" ]; then
    echo "📦 初始化Git仓库..."
    git init
fi

# 检查是否已配置远程仓库
if git remote get-url origin &> /dev/null; then
    echo "🔗 已配置远程仓库"
    CURRENT_URL=$(git remote get-url origin)
    echo "   当前地址：$CURRENT_URL"
    read -p "是否要修改远程仓库地址？(y/n): " change_url
    if [ "$change_url" = "y" ]; then
        git remote set-url origin "$GITHUB_REPO_URL"
        echo "✅ 远程仓库地址已更新"
    fi
else
    echo "🔗 添加远程仓库..."
    git remote add origin "$GITHUB_REPO_URL"
fi

echo ""

# 添加所有文件
echo "📄 添加文件到暂存区..."
git add .

echo ""
echo "💬 请输入提交信息（直接回车使用默认信息）："
read commit_msg
if [ -z "$commit_msg" ]; then
    commit_msg="Initial commit - Meeting Recorder App"
fi

# 提交更改
echo "📝 提交更改: $commit_msg"
git commit -m "$commit_msg"

echo ""

# 推送到GitHub
echo "🚀 推送到GitHub..."
echo "如果提示输入用户名和密码/Token，请输入你的GitHub凭据"
echo ""

git branch -M main
git push -u origin main

echo ""
echo "=========================================="
echo "  推送完成！"
echo "=========================================="
echo ""
echo "下一步："
echo "1. 访问你的GitHub仓库"
echo "2. 点击 'Actions' 标签"
echo "3. 点击 'Build Android APK' 工作流"
echo "4. 点击 'Run workflow' 按钮"
echo "5. 等待构建完成并下载APK"
echo ""
echo "提示：构建通常需要5-10分钟"
echo "=========================================="
