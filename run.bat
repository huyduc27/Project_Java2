@echo off
echo ================================================
echo   HE THONG QUAN LY TIEM CHUNG VIET NAM
echo ================================================
echo.

REM Kiem tra Java
echo [1/3] Kiem tra Java...
java --version >nul 2>&1
if errorlevel 1 (
    echo [ERROR] Khong tim thay Java! Vui long cai dat JDK 21.
    echo Tai tai: https://www.oracle.com/java/technologies/downloads/#java21
    pause
    exit /b 1
)
echo [OK] Java da duoc cai dat

REM Kiem tra Maven
echo [2/3] Kiem tra Maven...
mvn --version >nul 2>&1
if errorlevel 1 (
    echo [WARNING] Khong tim thay Maven!
    echo.
    echo Vui long chay bang mot trong cac cach sau:
    echo   1. Cai dat Maven va chay lai file nay
    echo   2. Mo project bang IntelliJ IDEA va chay truc tiep
    echo   3. Mo project bang Eclipse va chay truc tiep
    echo.
    echo Huong dan chi tiet trong file INSTALLATION.md
    pause
    exit /b 1
)
echo [OK] Maven da duoc cai dat

REM Chay ung dung
echo [3/3] Dang khoi dong ung dung...
echo.
mvn clean javafx:run

pause

