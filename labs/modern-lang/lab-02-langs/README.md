# Современные ЯП Лабораторная работа №2

## Скачать одну папку

```bash
git clone --filter=blob:none --no-checkout https://github.com/axstiz/Java-learning.git
cd Java-learning
git sparse-checkout init --no-cone
git sparse-checkout set '/labs/modern-lang/lab-02-langs/'
git checkout main
```

## Задания

### First.java

![First](TaskImages/First.png)

### Second.java

![Second](TaskImages/Second.png)

### Third.java

![Third](TaskImages/Third.png)

### Fourth.java

![Fourth](TaskImages/Fourth.png)

### lab1updated/ (рефактор ЛР №1)

![Fifth_lab1updated](TaskImages/Fifth_lab1updated.png)

## Запуск и возможности

Сборка всех заданий:

```bash
cd labs/modern-lang/lab-02-langs
javac -d build $(find src/main/java -name '*.java')
```

Основные задания:

| Класс | Что делает |
| --- | --- |
| `lab02langs.First` | выводит таблицу `tg(x)` для `0 <= x <= 90` с шагом 5 |
| `lab02langs.Second` | считает сумму `1.1 - 1.2 + 1.3 - ...` заданной длины `N` |
| `lab02langs.Third` | выводит цифры числа начиная с разряда единиц |
| `lab02langs.Fourth` | считает расстояние между двумя точками в 3D |

Все программы работают через меню `info`, `do`, `exit`; команда `do` запрашивает входные данные.

```bash
java -cp build lab02langs.First
java -cp build lab02langs.Second
java -cp build lab02langs.Third
java -cp build lab02langs.Fourth
```

Рефактор ЛР №1 (`lab1updated`):

| Класс | Что делает |
| --- | --- |
| `lab02langs.lab1updated.SecondLab1Updated` | вычисляет функцию `y = 4x^3 + 23x - 55` |
| `lab02langs.lab1updated.ThirdLab1Updated` | сравнивает два числа |
| `lab02langs.lab1updated.FourthLab1Updated` | считает кинетическую энергию с проверками |

```bash
java -cp build lab02langs.lab1updated.SecondLab1Updated
java -cp build lab02langs.lab1updated.ThirdLab1Updated
java -cp build lab02langs.lab1updated.FourthLab1Updated
```

## Выполнил

Вахрушев Матвей Евгеньевич, РИ-250912
