@echo off
setlocal
pushd "%~dp0" || exit /b 1
call "%~dp0mvnw.cmd" -B -ntp package -Pwindows-auth
if errorlevel 1 goto :failed
java "-Djava.library.path=%CD%\target\native" -cp "target\classes;target\dependency\*" week_03.frm_Menu
set "result=%errorlevel%"
popd
exit /b %result%

:failed
popd
exit /b 1
