@REM ----------------------------------------------------------------------------
@REM Maven Wrapper for Windows (DT074 Resilient Execution)
@REM ----------------------------------------------------------------------------
@echo off
setlocal

where mvn >nul 2>nul
if %ERRORLEVEL% equ 0 (
    mvn %*
    exit /b %ERRORLEVEL%
)

set MAVEN_HOME=%USERPROFILE%\.m2\wrapper\dists\apache-maven-3.9.6-bin\apache-maven-3.9.6
if exist "%MAVEN_HOME%\bin\mvn.cmd" (
    "%MAVEN_HOME%\bin\mvn.cmd" %*
    exit /b %ERRORLEVEL%
)

echo [INFO] Maven not found locally. Bootstrapping Apache Maven 3.9.6...
set ZIP_PATH=%TEMP%\apache-maven-3.9.6-bin.zip
set DEST_DIR=%USERPROFILE%\.m2\wrapper\dists\apache-maven-3.9.6-bin

python -c "import urllib.request, zipfile, os, sys; print('[INFO] Downloading Maven...'); urllib.request.urlretrieve('https://repo.maven.apache.org/maven2/org/apache/maven/apache-maven/3.9.6/apache-maven-3.9.6-bin.zip', r'%ZIP_PATH%'); print('[INFO] Extracting Maven...'); os.makedirs(r'%DEST_DIR%', exist_ok=True); zipfile.ZipFile(r'%ZIP_PATH%').extractall(r'%DEST_DIR%'); os.remove(r'%ZIP_PATH%'); print('[INFO] Bootstrap complete.')"

if exist "%MAVEN_HOME%\bin\mvn.cmd" (
    "%MAVEN_HOME%\bin\mvn.cmd" %*
    exit /b %ERRORLEVEL%
) else (
    echo [ERROR] Failed to bootstrap Maven automatically.
    exit /b 1
)
