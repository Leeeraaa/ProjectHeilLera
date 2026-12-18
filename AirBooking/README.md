# AirBooking — практические работы 4 и 5

Самостоятельная версия проекта с интерфейсом Swing, тестами JUnit 5 и Dockerfile. Все команды выполняются из папки AirBooking. Для работы нужен JDK 17 или новее.

## Демонстрация

В Windows откройте START.cmd и нажмите 5. Скрипт компилирует приложение из исходников. Выберите Москва — Сочи на 15 декабря 2026 года. При сортировке по цене первым будет HL404, по номеру — HL303. Забронируйте 3B и повторите действие для того же рейса. Вторая заявка будет отклонена. Брони сохраняются в памяти в течение сеанса.

Пункт 1 показывает консольное приложение, пункт 2 запускает тесты через Maven или JUnit Console, пункт 3 собирает и запускает Linux-контейнеры, пункт 4 открывает папку с тестами. Для первой загрузки зависимостей нужен интернет.

## Maven и Java

~~~sh
mvn clean verify
java -jar target/airbooking.jar Москва Сочи 2026-12-15 price 3B
javac --release 17 -encoding UTF-8 -cp target/classes -d target/classes Demo.java
java -cp target/classes Demo
~~~

## Docker

~~~sh
docker build --target build -t air-tests .
docker run --rm air-tests mvn -B test
docker build -t airbooking .
docker run --rm airbooking Москва Сочи 2026-12-15 number 3B
~~~

В контейнере запускается консольная программа. Графический интерфейс работает локально. Расписание в src/main/resources/flights.csv содержит учебные данные.
