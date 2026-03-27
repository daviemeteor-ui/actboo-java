@echo off
chcp 65001 >nul
setlocal enabledelayedexpansion

title ACTBOO Enterprise Auto Start & Health Check

:: ==============================
:: CONFIG (edit if needed)
:: ==============================
set BASE_DIR=D:\wroot\actboo-java
set MYSQL_CONTAINER=actboo-mysql
set REDIS_CONTAINER=actboo-redis
set NGINX_CONTAINER=actboo-nginx
set JAVA_PORT=8080
set NGINX_PORT=8895
set MAX_RETRY=10
set LOG_FILE=%BASE_DIR%\start.log

:: ==============================
:: LOG INIT
:: ==============================
echo ============================================= >> %LOG_FILE%
echo [%date% %time%] START ACTBOO >> %LOG_FILE%

:: ==============================
:: 1. Ensure Docker Running
:: ==============================
echo [1/7] Checking Docker...
docker version >nul 2>&1
IF %ERRORLEVEL% NEQ 0 (
    echo ❌ Docker not running, starting... >> %LOG_FILE%
    start "" "C:\Program Files\Docker\Docker\Docker Desktop.exe"
    call :waitDocker
) ELSE (
    echo ✅ Docker running >> %LOG_FILE%
)

:: ==============================
:: 2. Ensure Containers
:: ==============================
call :ensureContainer %MYSQL_CONTAINER%
call :ensureContainer %REDIS_CONTAINER%
call :ensureContainer %NGINX_CONTAINER%

:: ==============================
:: 3. Wait MySQL Ready
:: ==============================
echo [3/7] Waiting MySQL...
call :waitPort 3306

:: ==============================
:: 4. Wait Redis Ready
:: ==============================
echo [4/7] Waiting Redis...
call :waitPort 6379

:: ==============================
:: 5. Start Java
:: ==============================
echo [5/7] Checking Java...
netstat -ano | findstr :%JAVA_PORT% >nul
IF %ERRORLEVEL% NEQ 0 (
    echo ❌ Java not running, starting... >> %LOG_FILE%
    cd /d %BASE_DIR%
    start "ACTBOO-JAVA" cmd /c "mvn spring-boot:run"
    call :waitPort %JAVA_PORT%
) ELSE (
    echo ✅ Java running >> %LOG_FILE%
)

:: ==============================
:: 6. Check HTTP Health
:: ==============================
echo [6/7] Checking HTTP...
call :checkHttp http://localhost:%NGINX_PORT%

:: ==============================
:: 7. Open Page
:: ==============================
echo [7/7] Opening browser...
start http://localhost:%NGINX_PORT%

echo [%date% %time%] DONE >> %LOG_FILE%
echo 🚀 ACTBOO READY
pause
exit

:: ==============================
:: FUNCTIONS
:: ==============================

:ensureContainer
docker ps | findstr %1 >nul
IF %ERRORLEVEL% NEQ 0 (
    echo ❌ %1 not running, starting... >> %LOG_FILE%
    docker start %1 >> %LOG_FILE% 2>&1
) ELSE (
    echo ✅ %1 running >> %LOG_FILE%
)
exit /b

:waitDocker
set i=0
:waitDockerLoop
set /a i+=1
timeout /t 3 >nul
docker version >nul 2>&1
IF %ERRORLEVEL% EQU 0 (
    echo ✅ Docker ready >> %LOG_FILE%
    exit /b
)
IF %i% GEQ %MAX_RETRY% (
    echo ❌ Docker failed to start >> %LOG_FILE%
    exit /b
goto checkHttpLoop