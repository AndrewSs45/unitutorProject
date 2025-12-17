@echo off
REM Script para restaurar la Base de Datos UniTutor

set DB_NAME=grupo2_unitutor
set DB_USER=root
set DB_HOST=localhost

echo.
echo ===== Restaurador de Base de Datos UniTutor =====
echo.
echo Advertencia: Esto sobreescribira la base de datos actual
echo.
set /p BACKUP_FILE="Ingrese la ruta del archivo de backup: "

if not exist "%BACKUP_FILE%" (
    echo Error: Archivo no encontrado
    pause
    exit /b 1
)

echo.
echo Restaurando base de datos desde: %BACKUP_FILE%
echo.

mysql -u %DB_USER% -h %DB_HOST% %DB_NAME% < "%BACKUP_FILE%"

if errorlevel 1 (
    echo Error: No se pudo restaurar la base de datos
    pause
    exit /b 1
) else (
    echo Base de datos restaurada exitosamente
    pause
)
