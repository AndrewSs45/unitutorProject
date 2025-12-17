@echo off
REM Script para backup de la Base de Datos UniTutor

REM Configuración
set DB_NAME=grupo2_unitutor
set DB_USER=root
set DB_HOST=localhost
set BACKUP_DIR=%~dp0backups
set TIMESTAMP=%date:~10,4%-%date:~4,2%-%date:~7,2%_%time:~0,2%-%time:~3,2%-%time:~6,2%
set BACKUP_FILE=%BACKUP_DIR%\%DB_NAME%_backup_%TIMESTAMP%.sql

REM Crear directorio de backups si no existe
if not exist "%BACKUP_DIR%" mkdir "%BACKUP_DIR%"

echo Creando backup de la base de datos...
echo Archivo: %BACKUP_FILE%

REM Ejecutar mysqldump
mysqldump -u %DB_USER% -h %DB_HOST% %DB_NAME% > "%BACKUP_FILE%"

if errorlevel 1 (
    echo Error: No se pudo crear el backup
    pause
    exit /b 1
) else (
    echo Backup creado exitosamente
    echo Ubicación: %BACKUP_FILE%
    pause
)
