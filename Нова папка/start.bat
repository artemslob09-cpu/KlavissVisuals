@echo off
title KLAVISS VISUALS [KL] - Console & Launcher

set "MC_DIR=%APPDATA%\.minecraft"
set "MODS_DIR=%MC_DIR%\mods"
set "MOD_NAME=KlavissVisuals-1.0.0.jar"
set "LANG=RU"
set "LOCAL_JAR=%~dp0%MOD_NAME%"
set "BUILT_JAR=%~dp0build\libs\%MOD_NAME%"

:menu
cls
echo ============================================================
echo          KLAVISS VISUALS [KL] - 1.21.11 FABRIC
echo ============================================================
echo MC Dir   : %MC_DIR%
echo Mods Dir : %MODS_DIR%
echo Language : %LANG%
echo ============================================================
echo [1] Install KL visuals to mods folder
echo [2] Build .jar from source (requires Java 21)
echo [3] Open mods folder
echo [4] Switch language (RU / UK / EN)
echo [5] Launch Minecraft Launcher
echo [6] Install visuals and launch Minecraft
echo [0] Exit
echo ============================================================
set /p "choice=Select option [0-6]: "

if "%choice%"=="1" goto install_visuals
if "%choice%"=="2" goto build_jar
if "%choice%"=="3" goto open_mods
if "%choice%"=="4" goto switch_lang
if "%choice%"=="5" goto launch_mc
if "%choice%"=="6" goto install_and_launch
if "%choice%"=="0" exit
goto menu

:install_visuals
if not exist "%MODS_DIR%" mkdir "%MODS_DIR%"
if not exist "%MC_DIR%\config\klaviss" mkdir "%MC_DIR%\config\klaviss"
echo lang=%LANG%> "%MC_DIR%\config\klaviss\settings.properties"

if exist "%LOCAL_JAR%" (
    copy /Y "%LOCAL_JAR%" "%MODS_DIR%\%MOD_NAME%" >nul
    echo [OK] Installed %MOD_NAME% to %MODS_DIR%
    pause
    goto menu
)

if exist "%BUILT_JAR%" (
    copy /Y "%BUILT_JAR%" "%MODS_DIR%\%MOD_NAME%" >nul
    echo [OK] Installed built %MOD_NAME% to %MODS_DIR%
    pause
    goto menu
)

echo [!] Compiled %MOD_NAME% is not built yet.
echo [i] Config saved with language: %LANG%
echo [i] Upload this folder to GitHub to build the .jar automatically via GitHub Actions.
pause
goto menu

:build_jar
if exist "%~dp0gradlew.bat" (
    echo [*] Building %MOD_NAME% via Gradle...
    cd /d "%~dp0"
    call gradlew.bat build
    if exist "%BUILT_JAR%" (
        copy /Y "%BUILT_JAR%" "%LOCAL_JAR%" >nul
        echo [OK] Build complete! %MOD_NAME% is ready.
    ) else (
        echo [!] Build failed. Make sure Java 21 is installed.
    )
) else (
    echo [!] gradlew.bat not found in this folder.
)
pause
goto menu

:open_mods
if not exist "%MODS_DIR%" mkdir "%MODS_DIR%"
start "" "%MODS_DIR%"
timeout /t 2 >nul
goto menu

:switch_lang
if "%LANG%"=="RU" (
    set "LANG=UK"
) else if "%LANG%"=="UK" (
    set "LANG=EN"
) else (
    set "LANG=RU"
)
echo [+] Language set to: %LANG%
timeout /t 1 >nul
goto menu

:launch_mc
where minecraft-launcher.exe >nul 2>&1
if %errorlevel%==0 (
    start "" "minecraft-launcher.exe"
    goto end_script
)
if exist "C:\Program Files (x86)\Minecraft Launcher\MinecraftLauncher.exe" (
    start "" "C:\Program Files (x86)\Minecraft Launcher\MinecraftLauncher.exe"
    goto end_script
)
echo [!] Default MinecraftLauncher.exe not found. Open your launcher manually.
pause
goto end_script

:install_and_launch
if not exist "%MODS_DIR%" mkdir "%MODS_DIR%"
if not exist "%MC_DIR%\config\klaviss" mkdir "%MC_DIR%\config\klaviss"
echo lang=%LANG%> "%MC_DIR%\config\klaviss\settings.properties"
if exist "%LOCAL_JAR%" copy /Y "%LOCAL_JAR%" "%MODS_DIR%\%MOD_NAME%" >nul
if exist "%BUILT_JAR%" copy /Y "%BUILT_JAR%" "%MODS_DIR%\%MOD_NAME%" >nul
goto launch_mc

:end_script
timeout /t 3 >nul
exit
