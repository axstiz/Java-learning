# Современные ЯП Лабораторная работа №4

## Скачать одну папку

```bash
git clone --filter=blob:none --no-checkout https://github.com/axstiz/Java-learning.git
cd Java-learning
git sparse-checkout init --no-cone
git sparse-checkout set '/labs/modern-lang/lab-04-langs/'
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

Сборка всех заданий:

```bash
cd labs/modern-lang/lab-04-langs
javac -d build $(find src/main/java -name '*.java')
```

Задания:

| Класс | Что делает |
| --- | --- |
| `lab04langs.First` | моделирует датчик температуры с допустимым диапазоном и проверками |
| `lab04langs.Second` | показывает иерархию платежей и расчёт комиссии |
| `lab04langs.Third` | показывает наследование и полиморфизм на телах и кинетической энергии |
| `lab04langs.Fourth` | обрабатывает массив платежей и считает общую комиссию |

Все программы работают через меню `info`, `do`, `exit`; команда `do` запускает встроенный сценарий.

```bash
java -cp build lab04langs.First
java -cp build lab04langs.Second
java -cp build lab04langs.Third
java -cp build lab04langs.Fourth
```

## Выполнил

Вахрушев Матвей Евгеньевич, РИ-250912
