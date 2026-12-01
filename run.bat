@echo off
cd /d "%~dp0"
if not exist out mkdir out
if not exist data mkdir data
javac -encoding UTF-8 -d out src\beasiswa\*.java || (echo Gagal kompilasi. Pastikan JDK 17+ terpasang. & pause & exit /b 1)
echo Membuka http://localhost:8080 ...
java -cp out beasiswa.WebMain
pause
