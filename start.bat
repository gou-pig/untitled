@echo off
echo ========================================
echo 医保辅助分析管理系统 - 启动脚本
echo ========================================
echo.

echo [1/3] 检查Java环境...
java -version
if errorlevel 1 (
    echo 错误: 未检测到Java环境，请先安装Java 11或更高版本
    pause
    exit /b 1
)
echo.

echo [2/3] 进入后端目录...
cd backend
echo.

echo [3/3] 启动Spring Boot应用...
echo 提示: 按 Ctrl+C 可以停止服务
echo.
mvn spring-boot:run

pause
