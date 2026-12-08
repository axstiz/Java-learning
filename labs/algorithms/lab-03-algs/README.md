# Алгоритмы и анализ сложности Лабораторная работа №3

## Скачать одну папку

```bash
git clone --filter=blob:none --no-checkout https://github.com/axstiz/Java-learning.git
cd Java-learning
git sparse-checkout init --no-cone
git sparse-checkout set 'labs/algorithms/lab-03-algs'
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


## Структура

Общие классы вынесены в пакет `lab03algs.common`:

| Класс | Назначение |
| --- | --- |
| `GraphValidation` | проверки вершин, количества элементов и неотрицательных значений |
| `DirectedGraph` | ориентированный граф на списках смежности |
| `WeightedGraph` | неориентированный взвешенный граф на списках смежности |
| `Edge` | ребро графа с начальной вершиной, конечной вершиной и весом |
| `DisjointSet` | система непересекающихся множеств для алгоритма Краскала |
| `ArrayStack<T>` | собственный стек на массиве |
| `ArrayQueue<T>` | собственная очередь на массиве |
| `MinPriorityQueue<T>` | собственная очередь с приоритетом на двоичной куче |

`First` использует `DirectedGraph` и `ArrayStack`, `Second` — `WeightedGraph` и `MinPriorityQueue`, `Third` — `Edge` и `DisjointSet`, `Fourth` — `DirectedGraph` и `ArrayQueue`.

## Запуск и возможности

```bash
cd labs/algorithms/lab-03-algs
javac -d build $(find src/main/java -name '*.java')
```

| Класс | Что делает |
| --- | --- |
| `lab03algs.First` | обход ориентированного графа в глубину от вершины `s` |
| `lab03algs.Second` | алгоритм Дейкстры для минимальной стоимости переправ |
| `lab03algs.Third` | алгоритм Краскала для минимальной стоимости новых кабелей |
| `lab03algs.Fourth` | слои топологической сортировки по алгоритму Кана |

Все программы работают через меню `info`, `do`, `check`, `exit`:

- `do` — ввод своих данных;
- `check` — встроенный тест из задания.

```bash
java -cp build lab03algs.First
java -cp build lab03algs.Second
java -cp build lab03algs.Third
java -cp build lab03algs.Fourth
```

## Выполнил

Вахрушев Матвей Евгеньевич, РИ-250912
