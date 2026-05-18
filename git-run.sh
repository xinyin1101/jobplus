#!/bin/bash

# JobPlus - 求职招聘管理系统启动脚本

echo "=========================================="
echo "   JobPlus - 求职招聘管理系统"
echo "=========================================="
echo ""

# 颜色定义
RED='\033[0;31m'
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
NC='\033[0m' # No Color

# 检查 Java 环境
echo "[1/3] 检查 Java 环境..."
if ! command -v java &> /dev/null; then
    echo -e "${RED}[错误] 未找到 Java，请安装 JDK 1.8 或更高版本${NC}"
    exit 1
fi

JAVA_VERSION=$(java -version 2>&1 | awk -F '"' '/version/ {print $2}')
echo -e "${GREEN}[OK] Java 版本: $JAVA_VERSION${NC}"
echo ""

# 检查 Maven
echo "[2/3] 检查 Maven 环境..."
if command -v mvn &> /dev/null; then
    MVN_CMD="mvn"
    echo -e "${GREEN}[OK] Maven 环境正常${NC}"
elif [ -f "./mvnw" ]; then
    MVN_CMD="./mvnw"
    chmod +x ./mvnw
    echo -e "${YELLOW}[警告] 使用 Maven Wrapper${NC}"
else
    echo -e "${RED}[错误] 未找到 Maven，请安装 Maven 或添加 Maven Wrapper${NC}"
    exit 1
fi
echo ""

# 检查端口是否被占用
echo "[3/3] 检查端口 8080..."
if lsof -Pi :8080 -sTCP:LISTEN -t >/dev/null 2>&1; then
    echo -e "${YELLOW}[警告] 端口 8080 已被占用，尝试关闭占用进程...${NC}"
    lsof -Pi :8080 -sTCP:LISTEN -t | xargs kill -9 2>/dev/null
    sleep 2
fi
echo -e "${GREEN}[OK] 端口检查完成${NC}"
echo ""

# 启动应用
echo "=========================================="
echo "   应用启动中，请稍候..."
echo "   访问地址: http://localhost:8080"
echo "   H2控制台: http://localhost:8080/h2-console"
echo "=========================================="
echo ""

# 设置 JVM 参数
export MAVEN_OPTS="-Xms512m -Xmx1024m -XX:+UseG1GC"

# 运行应用
$MVN_CMD spring-boot:run

# 检查启动结果
if [ $? -ne 0 ]; then
    echo ""
    echo -e "${RED}[错误] 应用启动失败${NC}"
    exit 1
fi
