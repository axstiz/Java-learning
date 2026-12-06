# Лабораторная работа №1

## Запуск и возможности

```bash
cd labs/algorithms/MISTAKE-lab-01-algorithms
mvn clean test
```

- `mvn test` — запуск всех JUnit-тестов;
- `mvn -Dtest=FirstTaskTest test` — только один тест (аналогично `SecondTaskTest`, `ThirdTaskTest` и `FactorialTask*Test`);
- `mvn compile`, затем можно запустить демонстрационные `main`-классы:
  ```bash
  java -cp target/classes lab01.FirstTask
  java -cp target/classes lab01.SecondTask
  java -cp target/classes lab01.ThirdTask
  java -cp target/classes lab01.FactorialTask
  ```

Классы:

- `FirstTask` — рекурсивный подсчёт элементов массива с заданного индекса;
- `SecondTask` — вычисление члена арифметической прогрессии;
- `ThirdTask` — генерация корректных расстановок скобок (читает количество);
- `FactorialTask` — факториал в `long` и `BigInteger`.

## Скачать одну папку

```bash
git clone --filter=blob:none --no-checkout https://github.com/axstiz/Java-learning.git
cd Java-learning
git sparse-checkout init --no-cone
git sparse-checkout set '/labs/algorithms/MISTAKE-lab-01-algorithms/'
git checkout main
```

## Задания

### FactorialTask

![FactorialTask](Tasks/FactorialTask.png)

### FirstTask

![FirstTask](Tasks/FirstTask.png)

### SecondTask

![SecondTask](Tasks/SecondTask.png)

### ThirdTask

![ThirdTask](Tasks/ThirdTask.png)