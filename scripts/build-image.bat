@echo off

set IMAGE_NAME=student-management
set IMAGE_TAG=%1

if "%IMAGE_TAG%"=="" (
    set IMAGE_TAG=dev
)

echo Building %IMAGE_NAME%:%IMAGE_TAG% ...

cd /d "%~dp0..\app"

call mvn clean package -DskipTests

if errorlevel 1 (
    echo Maven build failed!
    exit /b 1
)

docker build -t %IMAGE_NAME%:%IMAGE_TAG% .

if errorlevel 1 (
    echo Docker build failed!
    exit /b 1
)

echo.
echo Image successfully created:
echo %IMAGE_NAME%:%IMAGE_TAG%