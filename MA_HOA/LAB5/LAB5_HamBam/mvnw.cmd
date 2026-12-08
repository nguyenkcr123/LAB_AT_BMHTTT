@echo off
setlocal
where mvn.cmd >nul 2>nul
if not errorlevel 1 goto :system_maven

set "LAB4_MAVEN_DIR=%USERPROFILE%\.m2\wrapper\dists\apache-maven-3.9.6-bin"
set "LAB4_MAVEN_CMD=%LAB4_MAVEN_DIR%\apache-maven-3.9.6\bin\mvn.cmd"
if exist "%LAB4_MAVEN_CMD%" goto :cached_maven

echo Downloading Apache Maven 3.9.6...
powershell.exe -NoProfile -Command "$ErrorActionPreference='Stop'; $archive=Join-Path $env:TEMP ('lab4-maven-'+[Guid]::NewGuid()+'.zip'); try { Invoke-WebRequest -UseBasicParsing -Uri 'https://repo.maven.apache.org/maven2/org/apache/maven/apache-maven/3.9.6/apache-maven-3.9.6-bin.zip' -OutFile $archive; Expand-Archive -LiteralPath $archive -DestinationPath $env:LAB4_MAVEN_DIR -Force } finally { if (Test-Path -LiteralPath $archive) { Remove-Item -LiteralPath $archive -Force } }"
if errorlevel 1 exit /b 1
if not exist "%LAB4_MAVEN_CMD%" exit /b 1

:cached_maven
call "%LAB4_MAVEN_CMD%" %*
exit /b %ERRORLEVEL%

:system_maven
call mvn.cmd %*
exit /b %ERRORLEVEL%
