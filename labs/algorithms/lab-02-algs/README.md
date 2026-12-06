# Алгоритмы и анализ сложности Лабораторная работа №2

## Скачать одну папку

```bash
git clone --filter=blob:none --no-checkout https://github.com/axstiz/Java-learning.git
cd Java-learning
git sparse-checkout init --no-cone
git sparse-checkout set 'labs/algorithms/lab-02-algs'
git checkout main
```

## Задания

### First.java

![First](TaskImages/First.png)

### Second.java

![Second](TaskImages/Second.png)

### Third.java

![Third](TaskImages/Third.png)


## Запуск и возможности

Сборка основных заданий:

```bash
cd labs/algorithms/lab-02-algs
javac -d build $(find src/main/java -name '*.java')
```

| Класс | Что делает |
| --- | --- |
| `lab02algs.First` | блочная (bucket) сортировка чисел из `[0, 1)` на фиксированных тестах |
| `lab02algs.Second` | сортировка подсчётом кодов `0..3` на фиксированных тестах |
| `lab02algs.Third` | поразрядная (radix) сортировка неотрицательных чисел на фиксированных тестах |

Программы не читают ввод и сразу печатают исходный и отсортированный массивы:

```bash
java -cp build lab02algs.First
java -cp build lab02algs.Second
java -cp build lab02algs.Third
```

Дополнительный Maven-проект `algo-linear-sorting`:

```bash
cd algo-linear-sorting
mvn compile
java -cp target/classes pavlov24.BucketSort
java -cp target/classes pavlov24.CountingSort
java -cp target/classes pavlov24.RadixSort
```

## Выполнил

Вахрушев Матвей Евгеньевич, РИ-250912
