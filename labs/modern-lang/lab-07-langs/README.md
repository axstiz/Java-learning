# Современные ЯП Лабораторная работа №7

## Скачать одну папку

```bash
git clone --filter=blob:none --no-checkout https://github.com/axstiz/Java-learning.git
cd Java-learning
git sparse-checkout init --no-cone
git sparse-checkout set '/labs/modern-lang/lab-07-langs/'
git checkout main
```

## Задание

Доработайте проект, созданный на предыдущих практических работах.

1. Задайте проекту собственный корневой пакет. Создайте иерархию пакетов и распределите классы по назначению. Например:
   ```
   ru.urfu.student.project
   ├── app
   ├── model
   ├── service
   └── exception
   ```
2. Обработайте не менее двух ситуаций с помощью подходящих стандартных исключений Java. Они должны быть связаны с логикой вашей программы.
3. Создайте собственное проверяемое исключение: оно должно наследоваться от Exception. Выбрасывайте его в подходящей операции программы и обработайте в месте вызова.
4. Создайте собственное непроверяемое исключение: оно должно наследоваться от RuntimeException. Выбрасывайте его при нарушении правила или недопустимом состоянии, связанном с вашей предметной областью.
5. Обработайте собственное непроверяемое исключение в подходящем месте программы. Для обоих собственных исключений предусмотрите понятные сообщения об ошибках.
6. Сохраните основные сценарии работы программы и продемонстрируйте обычный запуск, а также ситуации, в которых возникают и обрабатываются исключения.

## Структура проекта

```
ru.urfu.student.kinetics
├── app       — Main
├── model     — Body, BodyType, MaterialPoint, RotatingDisk, EnergySnapshot
├── service   — EnergyService
└── exception — EnergyCalculationException, DuplicateBodyException
```

## Запуск и возможности

```bash
cd labs/modern-lang/lab-07-langs
javac -d build $(find src/main/java -name '*.java')
java -cp build ru.urfu.student.kinetics.app.Main
```

Меню:

- `info` — назначение пакетов и исключений;
- `do` — обычный сценарий: полиморфный массив, энергии, сортировка и отчёт;
- `errors` — демонстрация `IllegalArgumentException`, `IllegalStateException`, `EnergyCalculationException` и `DuplicateBodyException`;
- `exit` — выход.

## Выполнил

Вахрушев Матвей Евгеньевич, РИ-250912
