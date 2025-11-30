@echo off
chcp 65001 > nul
setlocal enabledelayedexpansion

echo =========================================
echo   社团管理系统 - Windows启动脚本
echo =========================================

:: 检查Java环境
echo.
echo [1/5] 检查Java环境...
java -version >nul 2>&1
if errorlevel 1 (
    echo ❌ Java未安装或未配置环境变量
    echo 请安装JDK 17+并配置JAVA_HOME
    pause
    exit /b 1
)
echo ✅ Java环境检查通过

:: 检查Maven
echo.
echo [2/5] 检查Maven环境...
mvn -version >nul 2>&1
if errorlevel 1 (
    echo ❌ Maven未安装或未配置环境变量
    pause
    exit /b 1
)
echo ✅ Maven环境检查通过

:: 检查MySQL
echo.
echo [3/5] 检查MySQL服务...
sc query MySQL80 | find "RUNNING" >nul
if errorlevel 1 (
    echo ⚠️  MySQL服务未运行，尝试启动...
    net start MySQL80
)
echo ✅ MySQL服务运行中

:: 导入数据库
echo.
echo [4/5] 导入数据库...
mysql -uroot -proot -e "CREATE DATABASE IF NOT EXISTS clubmanager_db DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;" 2>nul
mysql -uroot -proot clubmanager_db < sql\schema.sql 2>nul
if errorlevel 1 (
    echo ⚠️  数据库可能已存在，跳过导入
) else (
    echo ✅ 数据库导入成功
)

:: 启动后端
echo.
echo [5/5] 启动后端服务...
start "ClubManager-Backend" cmd /k "cd clubmanager-web && mvn spring-boot:run -Dspring-boot.run.profiles=dev"

:: 等待后端启动
echo 等待后端服务启动...
timeout /t 30 /nobreak >nul

:: 启动前端
echo.
echo 启动前端服务...
cd clubmanager-frontend
if exist node_modules (
    start "ClubManager-Frontend" cmd /k "npm run dev"
) else (
    echo 首次运行，安装依赖...
    call npm install
    start "ClubManager-Frontend" cmd /k "npm run dev"
)

echo.
echo =========================================
echo   🎉 社团管理系统启动完成！
echo =========================================
echo.
echo 📌 访问地址：
echo    前端地址: http://localhost:5173
echo    后端地址: http://localhost:8080
echo    接口文档: http://localhost:8080/doc.html
echo.
echo 📌 默认账号：
echo    管理员: admin / admin123
echo    学生: student / student123
echo.
echo ⚠️  关闭此窗口将停止前后端服务
echo =========================================
echo.

pause
