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
