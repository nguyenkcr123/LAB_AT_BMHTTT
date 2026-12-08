@echo off
setlocal
pushd "%~dp0" || exit /b 1
call mvnw.cmd -B -ntp -q package
if errorlevel 1 (
    popd
    exit /b 1
)
java -Dfile.encoding=UTF-8 -cp "target\classes;target\dependency\*" week_05.frm_Menu
set "result=%errorlevel%"
popd
exit /b %result%
