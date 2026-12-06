# Современные ЯП Лабораторная работа №3

## Скачать одну папку

```bash
git clone --filter=blob:none --no-checkout https://github.com/axstiz/Java-learning.git
cd Java-learning
git sparse-checkout init --no-cone
git sparse-checkout set '/labs/modern-lang/lab-03-langs/'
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

### lab2updated/ (рефактор ЛР №2)

![Fifth_lab1updated](TaskImages/Fifth_lab2updated.png)

## Запуск и возможности

Сборка всех заданий:

```bash
cd labs/modern-lang/lab-03-langs
javac -d build $(find src/main/java -name '*.java')
```

Основные задания:

| Класс | Что делает |
| --- | --- |
| `lab03langs.First` | выводит элементы с нечётными индексами, затем с чётными в обратном порядке |
| `lab03langs.Second` | считает количество участков монотонного убывания массива |
| `lab03langs.Third` | строит массив `C`, где `C[i] = max(A[i], B[i])` |
| `lab03langs.Fourth` | выводит квадратную матрицу «уголками» |

Меню: `info`, `do`, `exit`. Команда `do` запрашивает размер и элементы.

```bash
java -cp build lab03langs.First
java -cp build lab03langs.Second
java -cp build lab03langs.Third
java -cp build lab03langs.Fourth
```

Рефактор ЛР №2 (`lab2updated`):

| Класс | Что делает |
| --- | --- |
| `lab03langs.lab2updated.FirstLab2Updated` | таблица `tg(x)` через массив |
| `lab03langs.lab2updated.SecondLab2Updated` | сумма последовательности и команда `check` для `N = 1..100` |
| `lab03langs.lab2updated.ThirdLab2Updated` | цифры числа и команда `check` |
| `lab03langs.lab2updated.FourthLab2Updated` | расстояние между точками в 3D |

```bash
java -cp build lab03langs.lab2updated.FirstLab2Updated
java -cp build lab03langs.lab2updated.SecondLab2Updated
java -cp build lab03langs.lab2updated.ThirdLab2Updated
java -cp build lab03langs.lab2updated.FourthLab2Updated
```

## Выполнил

Вахрушев Матвей Евгеньевич, РИ-250912
