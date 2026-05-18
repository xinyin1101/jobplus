@echo off
chcp 65001 >nul
echo ==========================================
echo    JobPlus - 求职招聘管理系统
echo ==========================================
echo.

REM 检查 Java 环境
echo [1/3] 检查 Java 环境...
java -version >nul 2>&1
if errorlevel 1 (
    echo [错误] 未找到 Java，请安装 JDK 1.8 或更高版本
    pause
    exit /b 1
)
for /f "tokens=3" %%g in ('java -version 2^>^&1 ^| findstr /i "version"') do (
    set JAVA_VERSION=%%g
)
echo [OK] Java 版本: %JAVA_VERSION%
echo.

REM 检查 Maven
echo [2/3] 检查 Maven 环境...
mvn -version >nul 2>&1
if errorlevel 1 (
    echo [警告] 未找到 Maven，尝试使用 mvnw...
    if not exist "mvnw.cmd" (
        echo [错误] 未找到 Maven Wrapper，请安装 Maven
        pause
        exit /b 1
    )
    set MVN_CMD=mvnw.cmd
) else (
    set MVN_CMD=mvn
)
echo [OK] Maven 环境正常
echo.

REM 启动应用
echo [3/3] 启动 JobPlus 应用...
echo.
echo ==========================================
echo    应用启动中，请稍候...
echo    访问地址: http://localhost:8080
echo    H2控制台: http://localhost:8080/h2-console
echo ==========================================
echo.

%MVN_CMD% spring-boot:run

if errorlevel 1 (
    echo.
    echo [错误] 应用启动失败
    pause
    exit /b 1
)

pause
