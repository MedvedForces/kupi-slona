# kupi-slona

Небольшая консольная программа «Купи слона».

## Требования

- JDK 17 или новее
- Maven

## Сборка и запуск

```sh
mvn test
mvn package
java -cp target/classes ru.oop.slon.SlonCli
```

Программа отвечает на введённые строки. Команда `\help` выводит список команд,
а `\exit` завершает работу. Конец ввода (например, Ctrl+D в Unix или Ctrl+Z
затем Enter в Windows) также завершает программу.
