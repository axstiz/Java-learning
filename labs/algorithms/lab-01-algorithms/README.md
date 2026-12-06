# Алгоритмы и анализ сложности Лабораторная работа №1

## Содержимое

В этой папке находится файл `Графики алгоритмов.xlsx` с результатами исследования.

## Запуск и возможности

Исполняемого кода в этой папке нет. Реализация заданий ЛР №1 с тестами находится в `labs/algorithms/MISTAKE-lab-01-algorithms`:

```bash
cd labs/algorithms/MISTAKE-lab-01-algorithms
mvn clean test
```

Там же можно запустить демонстрационные `main`-классы `lab01.FirstTask`, `lab01.SecondTask`, `lab01.ThirdTask` и `lab01.FactorialTask` через `java -cp target/classes ...`.

## Скачать одну папку

```bash
git clone --filter=blob:none --no-checkout https://github.com/axstiz/Java-learning.git
cd Java-learning
git sparse-checkout init --no-cone
git sparse-checkout set '/labs/algorithms/lab-01-algorithms/' '/labs/algorithms/MISTAKE-lab-01-algorithms/'
git checkout main
```

## Выполнил

Вахрушев Матвей Евгеньевич, РИ-250912
