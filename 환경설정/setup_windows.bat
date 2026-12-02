@echo off
setlocal
title Java class setup
echo ============================================
echo  Java class setup (JDK 21 + VS Code)
echo ============================================

where winget >nul 2>nul
if errorlevel 1 (
    echo [ERROR] winget not found. Please follow the manual install in the guide.
    goto :fail
)

echo.
echo [1/3] JDK 21
winget list --id EclipseAdoptium.Temurin.21.JDK -e --source winget --accept-source-agreements >nul 2>nul
if not errorlevel 1 (
    echo Already installed. Skip.
) else (
    winget install --id EclipseAdoptium.Temurin.21.JDK -e --source winget --accept-source-agreements --accept-package-agreements
    if errorlevel 1 (
        echo [ERROR] JDK install failed.
        goto :fail
    )
)

echo.
echo [2/3] VS Code
set "CODE="
call :findcode
if defined CODE (
    echo Already installed. Skip.
) else (
    winget install --id Microsoft.VisualStudioCode -e --source winget --accept-source-agreements --accept-package-agreements
    call :findcode
)
if not defined CODE (
    echo [ERROR] VS Code not found.
    goto :fail
)

echo.
echo [3/3] VS Code extensions
call "%CODE%" --install-extension vscjava.vscode-java-pack
if errorlevel 1 (
    echo [ERROR] Java extension install failed.
    goto :fail
)
call "%CODE%" --install-extension MS-CEINTL.vscode-language-pack-ko

echo.
echo ============================================
echo  DONE. Close all VS Code windows and reopen.
echo ============================================
pause
exit /b 0

:findcode
for %%P in ("%LOCALAPPDATA%\Programs\Microsoft VS Code\bin\code.cmd" "%ProgramFiles%\Microsoft VS Code\bin\code.cmd") do if exist "%%~P" set "CODE=%%~P"
exit /b 0

:fail
echo.
echo Setup did not finish. Show this window to your teacher.
pause
exit /b 1
