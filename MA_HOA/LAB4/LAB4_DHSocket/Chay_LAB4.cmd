@echo off
setlocal
pushd "%~dp0" || exit /b 1
set "main=week_04.frm_Menu"
if /I "%~1"=="server" set "main=week_04.socket_Server"
if /I "%~1"=="client" set "main=week_04.socket_Client"
call "%~dp0mvnw.cmd" -B -ntp -q package
if errorlevel 1 goto :failed
chcp 65001 >nul
java -Dfile.encoding=UTF-8 -cp "target\classes;target\dependency\*" %main% %2 %3
set "result=%errorlevel%"
popd
exit /b %result%

:failed
popd
exit /b 1
