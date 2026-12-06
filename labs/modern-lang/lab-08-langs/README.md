# Современные ЯП Лабораторная работа №8

## Скачать одну папку

```bash
git clone --filter=blob:none --no-checkout https://github.com/axstiz/Java-learning.git
cd Java-learning
git sparse-checkout init --no-cone
git sparse-checkout set '/labs/modern-lang/lab-08-langs/'
git checkout main
```

## Задание

Продолжаем работу над собственным проектом из прошлых практических работ.

1. Если проект ещё не использует Maven, перенесите его в Maven-структуру и настройте сборку. Затем выберите формат: CSV или JSON.
2. Подключите подходящую библиотеку через `pom.xml`.
3. Выберите сущность или коллекцию, которую приложение должно сохранять.
4. Реализуйте чтение при запуске и запись после изменения данных.
5. Проверьте постоянную память: добавьте данные, завершите программу и убедитесь, что после запуска они восстановились.

Можно использовать Commons CSV для табличных данных либо Jackson для объектов и коллекций. Использовать обе библиотеки в задании не требуется.

## Запуск и возможности

```bash
cd labs/modern-lang/lab-08-langs
mvn compile exec:java
```

При первом запуске создаётся `bodies.csv` с четырьмя демонстрационными телами. После команды `add` коллекция сохраняется автоматически, при следующем запуске данные загружаются из файла.

Меню:

- `info` — описание проекта, Maven, CSV и пути к файлу данных;
- `do` — отчёт по загруженным телам;
- `add` — добавить тело: тип (`1` — материальная точка, `2` — вращающийся диск), имя одним словом, массу и скорость либо радиус и угловую скорость;
- `errors` — демонстрация исключений;
- `exit` — выход.

Проверка постоянной памяти: выполните `add`, затем `exit`, снова запустите программу и убедитесь, что добавленное тело восстановилось.

## Формат данных

`bodies.csv` содержит коллекцию тел со столбцами:

```
type,name,mass,speed,radius,angularVelocity
```

- `type` — `MATERIAL_POINT` или `ROTATING_DISK`;
- для материальной точки заполняется `speed`;
- для вращающегося диска заполняются `radius` и `angularVelocity`.

Для чтения и записи используется Apache Commons CSV.

## Структура проекта

```
lab-08-langs
├── pom.xml
├── README.md
├── bodies.csv (создаётся приложением)
└── src/main/java/ru/urfu/student/kinetics
    ├── app       — Main
    ├── model     — Body, BodyType, MaterialPoint, RotatingDisk, EnergySnapshot
    ├── service   — EnergyService, BodyRepository, BodyCsvStorage
    └── exception — EnergyCalculationException, DuplicateBodyException
```

## Выполнил

Вахрушев Матвей Евгеньевич, РИ-250912
