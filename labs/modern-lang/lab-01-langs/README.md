# Современные ЯП Лабораторная работа №1

## Скачать одну папку

```bash
git clone --filter=blob:none --no-checkout https://github.com/axstiz/Java-learning.git
cd Java-learning
git sparse-checkout init --no-cone
git sparse-checkout set '/labs/modern-lang/lab-01-langs/'
git checkout main
```

## Запуск и возможности

Сборка всех заданий:

```bash
cd labs/modern-lang/lab-01-langs
javac -d build $(find src/main/java -name '*.java')
```

Задания:

| Класс | Что делает |
| --- | --- |
| `lab01langs.First` | объявляет переменные разных типов; вывода нет |
| `lab01langs.Second` | вычисляет `y = 4x^3 + 23x - 55` по введённому `x` |
| `lab01langs.Third` | сравнивает `x` и `y`: возвращает 2, если `x > y`, иначе 1 |
| `lab01langs.Fourth` | считает кинетическую энергию `E = m*v^2/2`, проверяет массу и скорость |

Запуск:

```bash
java -cp build lab01langs.First
java -cp build lab01langs.Second
java -cp build lab01langs.Third
java -cp build lab01langs.Fourth
```

`Second`, `Third` и `Fourth` читают числа из консоли.

## Выполнил

Вахрушев Матвей Евгеньевич, РИ-250912
