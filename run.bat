@echo off
setlocal
cd /d "%~dp0"
echo ==============================================
echo Building Employee Record Management System
echo ==============================================

where javac >nul 2>nul
if errorlevel 1 (
  echo ERROR: Java JDK is not installed or javac is not in PATH.
  echo Install a JDK and reopen this window.
  pause
  exit /b 1
)

if not exist build mkdir build
for %%P in (phase1 phase2 phase3 phase4) do (
  if not exist "build\%%P" mkdir "build\%%P"
)

echo [1/5] Compiling Phase 1...
javac -encoding UTF-8 -d build\phase1 phase1\EmployeeRecordManagementSystem.java
if errorlevel 1 goto failed

echo [2/5] Compiling Phase 2...
javac -encoding UTF-8 -d build\phase2 phase2\EmployeeRecordManagementPhase2.java
if errorlevel 1 goto failed

echo [3/5] Compiling Phase 3...
javac -encoding UTF-8 -d build\phase3 phase3\EmployeeRecordManagementPhase3.java
if errorlevel 1 goto failed

echo [4/5] Compiling Phase 4...
javac -encoding UTF-8 -d build\phase4 phase4\EmployeeRecordManagementPhase4.java
if errorlevel 1 goto failed

echo [5/5] Compiling main launcher...
javac -encoding UTF-8 -d build Launcher.java
if errorlevel 1 goto failed

echo.
echo BUILD SUCCESSFUL. Starting the combined project...
java -cp build Launcher
goto end

:failed
echo.
echo BUILD FAILED. Read the compiler error above.
pause
exit /b 1

:end
endlocal
