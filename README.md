## Требования
- JDK 11+
- Maven
- Chrome (для web)
- Android Emulator/Device + adb
- Appium Server (appium)
- Установленное приложение Wikipedia на устройстве/эмуляторе

## Запуск
Web:
mvn -Dgroups=web test

Mobile:
mvn -Dgroups=mobile test

Проверка всего:
chmod +x run-check.sh
./run-check.sh
