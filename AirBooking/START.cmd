@echo off
setlocal
chcp 65001 >nul
cd /d "%~dp0"
set "BIN="
for /f "delims=" %%i in ('where javac 2^>nul') do if not defined BIN set "BIN=%%~dpi"
if defined BIN set "PATH=%BIN%;%PATH%"
if defined BIN for %%j in ("%BIN%..") do set "JAVA_HOME=%%~fj"
if "%~1"=="demo" goto demo
if "%~1"=="test" goto test
if "%~1"=="docker" goto docker
:menu
echo.
echo   AirBooking   /   Мазур Валерия   /   ЭПБО-02-25
echo   1   Показать работу Java без интернета
echo   2   Запустить JUnit 5   (первая загрузка через интернет)
echo   3   Собрать в Docker, проверить Maven и запустить контейнер
echo   4   Открыть папку с тестами
echo   5   Открыть окно бронирования Java
echo   0   Закрыть
choice /c 123450 /n /m "Нажми цифру: "
if errorlevel 6 exit /b 0
if errorlevel 5 goto window
if errorlevel 4 goto folder
if errorlevel 3 goto docker
if errorlevel 2 goto test
:demo
call :buildapp || goto fail
echo Москва — Сочи. Сначала по цене, затем по номеру
java -Dstdout.encoding=UTF-8 -Dstderr.encoding=UTF-8 -Dfile.encoding=UTF-8 -cp target\app io.github.leeeraaa.airbooking.Main Москва Сочи 2026-12-15 price 3B || goto fail
echo.
java -Dstdout.encoding=UTF-8 -Dstderr.encoding=UTF-8 -Dfile.encoding=UTF-8 -cp target\app io.github.leeeraaa.airbooking.Main Москва Сочи 2026-12-15 number 3B || goto fail
echo.
echo Проверка отсутствующей даты
java -Dstdout.encoding=UTF-8 -Dstderr.encoding=UTF-8 -Dfile.encoding=UTF-8 -cp target\app io.github.leeeraaa.airbooking.Main Москва Казань 2026-12-17 price 3B || goto fail
goto done
:folder
start "" explorer.exe "%CD%\src\test\java\io\github\leeeraaa\airbooking"
goto menu
:test
where mvn >nul 2>nul
if errorlevel 1 goto standalone
call mvn -B clean test || goto fail
goto done
:standalone
set "JUNIT=junit-platform-console-standalone-1.11.4.jar"
if not exist ".tools" mkdir ".tools"
if exist ".tools\%JUNIT%" goto compile
echo Загрузка JUnit с Maven Central
curl.exe -fsSL --connect-timeout 12 --max-time 100 "https://repo.maven.apache.org/maven2/org/junit/platform/junit-platform-console-standalone/1.11.4/%JUNIT%" -o ".tools\junit.part" || goto fail
jar tf ".tools\junit.part" >nul || goto fail
ren ".tools\junit.part" "%JUNIT%" || goto fail
:compile
set "OUT=target\console-%RANDOM%-%RANDOM%"
mkdir "%OUT%" || goto fail
set "PKG=java\io\github\leeeraaa\airbooking"
javac --release 17 -encoding UTF-8 -cp ".tools\%JUNIT%" -d "%OUT%" src\main\%PKG%\*.java src\test\%PKG%\*.java || goto fail
copy /y src\main\resources\flights.csv "%OUT%\" >nul || goto fail
java -Dstdout.encoding=UTF-8 -Dstderr.encoding=UTF-8 -Dfile.encoding=UTF-8 -jar ".tools\%JUNIT%" execute --class-path "%OUT%" --scan-class-path --fail-if-no-tests --disable-ansi-colors --reports-dir "%OUT%\reports" || goto fail
goto done
:docker
where docker >nul 2>nul || goto missing
docker info >nul 2>nul || goto missing
docker build --target build --progress=plain -t mazur-air-tests . || goto fail
docker run --rm mazur-air-tests mvn -B test || goto fail
docker build -t mazur-airbooking . || goto fail
docker run --rm mazur-airbooking || goto fail
docker run --rm mazur-airbooking Москва Сочи 2026-12-15 price 3B || goto fail
docker run --rm mazur-airbooking Москва Сочи 2026-12-15 number 3B || goto fail
goto done
:missing
echo Docker недоступен. Проверь установку и запуск Docker Desktop.
:fail
echo Шаг не завершён. Посмотри сообщение выше.
if not "%~1"=="" exit /b 1
goto menu
:done
if not "%~1"=="" exit /b 0
goto menu
:window
call :buildapp || goto fail
java -cp target\app Demo || goto fail
goto menu

:buildapp
if not exist target\app mkdir target\app
javac --release 17 -encoding UTF-8 -d target\app src\main\java\io\github\leeeraaa\airbooking\*.java Demo.java || exit /b 1
copy /y src\main\resources\flights.csv target\app\ >nul || exit /b 1
exit /b 0
