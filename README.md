# TipCalc — калькулятор чаевых

Учебное Android-приложение на **Kotlin + XML** для демонстрации двух видов тестирования: **unit-тестов (JUnit)** и **UI-тестов (Espresso)**.

![Kotlin](https://img.shields.io/badge/Kotlin-2.x-7F52FF?logo=kotlin&logoColor=white)
![Android](https://img.shields.io/badge/Android-minSdk%2024-3DDC84?logo=android&logoColor=white)
![UI](https://img.shields.io/badge/UI-XML%20%2B%20Material-blue)
![Unit tests](https://img.shields.io/badge/unit%20tests-18-brightgreen)
![Espresso](https://img.shields.io/badge/Espresso-6-brightgreen)
![License](https://img.shields.io/badge/license-MIT-lightgrey)

<p align="center">
  <img src="docs/screenshots/main.png" width="230" alt="Главный экран">
  <img src="docs/screenshots/result.png" width="230" alt="Результат расчёта">
  <img src="docs/screenshots/error.png" width="230" alt="Сообщение об ошибке">
</p>

<p align="center">
  <img src="docs/demo.webm" width="230" alt="Демонстрация работы приложения">
</p>

## Содержание

- [О проекте](#о-проекте)
- [Быстрый старт](#быстрый-старт)
- [Как это работает](#как-это-работает)
- [Структура проекта](#структура-проекта)
- [Архитектура](#архитектура)
- [Тесты](#тесты)
- [Сценарий демонстрации](#сценарий-демонстрации)
- [Задания для самостоятельной работы](#задания-для-самостоятельной-работы)
- [Частые проблемы](#частые-проблемы)
- [Лицензия](#лицензия)

## О проекте

Пользователь вводит сумму счёта и процент чаевых, а приложение показывает размер чаевых и итоговую сумму. Само приложение простое. Главная цель проекта в том, чтобы на маленьком примере показать, **как писать код, который удобно тестировать**.

Ключевая идея: `MainActivity` ничего не считает и не проверяет. Она только читает поля, вызывает отдельные Kotlin-объекты и показывает результат. Поэтому логику можно проверять быстрыми тестами на JVM без эмулятора, а экран целиком проверять Espresso на устройстве.

### Что демонстрирует проект

- Вынесение бизнес-логики из `Activity` в отдельные объекты
- Валидацию ввода с результатом в виде `sealed interface`
- Unit-тесты: обычные сценарии, граничные значения, исключения
- Espresso-тесты: ввод текста, нажатия, проверка видимости и текста
- Работу со строковыми ресурсами в тестах (`withText(R.string...)`)
- Структуру тестов: `test/` и `androidTest/`

### Возможности

- Расчёт чаевых и итоговой суммы с округлением до копеек
- Ввод суммы с точкой или запятой (`100.5` и `100,5`)
- Понятные сообщения для четырёх видов ошибок ввода
- Кнопка сброса формы

### Технологии

| Область | Технология | Версия |
|---|---|---|
| Язык | Kotlin | 2.x |
| UI | XML, Material Components | — |
| Unit-тесты | JUnit 4 | 4.13.2 |
| UI-тесты | Espresso | 3.7.0 |
| Тестовый раннер | AndroidX Test (`ext:junit`) | 1.3.0 |
| Сборка | Gradle (Kotlin DSL) | — |

## Быстрый старт

### Требования

- Android Studio (актуальная стабильная версия)
- JDK 17
- Эмулятор или телефон с Android 7.0+ (API 24+)

### Запуск

1. Склонируйте репозиторий:

   ```bash
   git clone https://github.com/<your-name>/TipCalc.git
   ```

2. Откройте папку проекта в Android Studio: **File → Open**.
3. Дождитесь завершения Gradle Sync.
4. Выберите конфигурацию `app` и нажмите **Run**.

## Как это работает

### Правила ввода

| Поле | Правило | Ошибка |
|---|---|---|
| Сумма счёта | Не пустое | Введите сумму счёта |
| Сумма счёта | Положительное конечное число, точка или запятая | Сумма должна быть положительным числом |
| Процент | Не пустое | Введите процент чаевых |
| Процент | Целое число от 0 до 100 | Процент — целое число от 0 до 100 |

### Пример расчёта

| Счёт | Процент | Чаевые | Итого |
|---|---|---|---|
| 100 | 10 | 10.00 | 110.00 |
| 59.90 | 12 | 7.19 | 67.09 |
| 250 | 0 | 0.00 | 250.00 |

Результат округляется до двух знаков после запятой. Сумма форматируется с фиксированной локалью `Locale.US`, поэтому тесты дают одинаковый результат на любом устройстве.

## Структура проекта

```text
app/src
├── main
│   ├── java/com/example/tipcalc
│   │   ├── MainActivity.kt       # UI: читает поля и показывает результат
│   │   ├── InputValidator.kt     # проверка ввода → Success / Failure
│   │   ├── TipCalculator.kt      # расчёт чаевых и итога
│   │   └── MoneyFormatter.kt     # форматирование суммы
│   └── res
│       ├── layout/activity_main.xml
│       └── values/               # strings, colors, themes
├── test/java/com/example/tipcalc          # unit-тесты (JVM)
│   ├── TipCalculatorTest.kt
│   ├── InputValidatorTest.kt
│   └── MoneyFormatterTest.kt
└── androidTest/java/com/example/tipcalc   # Espresso-тесты (устройство)
    └── MainActivityTest.kt
```

## Архитектура

```mermaid
flowchart LR
    subgraph App["Код приложения"]
        A[MainActivity] --> B[InputValidator]
        A --> C[TipCalculator]
        A --> D[MoneyFormatter]
    end

    subgraph Tests["Тесты"]
        U[Unit-тесты<br/>JUnit, JVM] -.-> B
        U -.-> C
        U -.-> D
        E[Espresso-тесты<br/>устройство] -.-> A
    end
```

Порядок работы при нажатии «Рассчитать»:

```mermaid
sequenceDiagram
    participant U as Пользователь
    participant A as MainActivity
    participant V as InputValidator
    participant C as TipCalculator

    U->>A: нажимает «Рассчитать»
    A->>V: validate(счёт, процент)
    alt ввод некорректен
        V-->>A: Failure(error)
        A-->>U: показывает текст ошибки
    else ввод корректен
        V-->>A: Success(счёт, процент)
        A->>C: calculateTip / calculateTotal
        C-->>A: значения
        A-->>U: показывает чаевые и итог
    end
```

## Тесты

Всего 24 теста: 18 unit-тестов и 6 Espresso-тестов.

### Unit-тесты

Работают на JVM, устройство не нужно, весь набор выполняется за секунды.

```bash
./gradlew test
```

Запуск одного класса:

```bash
./gradlew test --tests "com.example.tipcalc.TipCalculatorTest"
```

HTML-отчёт: `app/build/reports/tests/testDebugUnitTest/index.html`

| Класс | Тестов | Что проверяет |
|---|---|---|
| `TipCalculatorTest` | 6 | Расчёт, округление, ноль процентов, исключение при отрицательном счёте |
| `InputValidatorTest` | 10 | Пустой и некорректный ввод, запятая, `NaN` и `Infinity`, границы 0 и 100 |
| `MoneyFormatterTest` | 2 | Два знака после запятой, округление |

### Espresso-тесты

Запускают приложение на эмуляторе или телефоне и действуют как пользователь.

```bash
./gradlew connectedAndroidTest
```

Запуск одного класса:

```bash
./gradlew connectedAndroidTest -Pandroid.testInstrumentationRunnerArguments.class=com.example.tipcalc.MainActivityTest
```

HTML-отчёт: `app/build/reports/androidTests/connected/`

Перед запуском отключите анимации в «Параметрах разработчика»: масштаб анимации окна, масштаб анимации перехода и длительность анимации. Иначе тесты могут работать нестабильно.

| Тест | Что проверяет |
|---|---|
| `initialState_errorAndResultAreHidden` | При запуске ошибка и результат скрыты |
| `emptyBill_showsEmptyBillError` | Пустой счёт → сообщение об ошибке |
| `percentOutOfRange_showsInvalidPercentError` | Процент 150 → сообщение об ошибке |
| `validInput_showsTipAndTotal` | 100 и 10% → «10.00» и «110.00» |
| `validInputAfterError_hidesError` | После исправления ввода ошибка исчезает |
| `reset_clearsFieldsAndHidesResult` | «Сбросить» очищает поля и скрывает результат |

### Соглашения

- Имя теста: `метод_условие_ожидаемыйРезультат`
- Структура теста: Arrange → Act → Assert (подготовка, действие, проверка)
- Пакеты тестов повторяют пакеты основного кода
- Тексты в Espresso сравниваются через `R.string...`, а не через строки в коде

## Сценарий демонстрации

1. Запустите `./gradlew test`. Все 18 тестов зелёные.
2. В `TipCalculator` замените `/ 100.0` на `/ 10.0` и запустите тесты снова. Часть тестов упадёт, а по их именам видно, что сломалось.
3. Верните формулу назад.
4. Запустите `./gradlew connectedAndroidTest` и понаблюдайте на эмуляторе, как тест сам вводит текст и нажимает кнопки.
5. Сравните время выполнения unit-тестов и Espresso и обсудите, почему логику выносят из `Activity`.

## Задания для самостоятельной работы

| Уровень | Задание |
|---|---|
| Лёгкое | Добавьте unit-тест для счёта `0,01` и для процента `100` |
| Лёгкое | Добавьте Espresso-тест для суммы с запятой (`100,5`) |
| Среднее | Сломайте формулу в `TipCalculator` и объясните, какие тесты упали и почему |
| Среднее | Перепишите повторяющиеся проверки в `InputValidatorTest` через `Parameterized` |
| Сложное | Поверните экран после расчёта: результат пропадёт. Напишите Espresso-тест с `scenario.recreate()`, который это покажет, затем исправьте баг через `onSaveInstanceState` |
| Сложное | Добавьте разделение счёта на нескольких человек: новая логика, unit-тесты и Espresso-тест |

## Частые проблемы

<details>
<summary>Gradle Sync завершается с ошибкой версии JDK</summary>

Откройте **Settings → Build, Execution, Deployment → Build Tools → Gradle** и выберите JDK 17 в поле **Gradle JDK**.

</details>

<details>
<summary>connectedAndroidTest пишет «No connected devices»</summary>

Запустите эмулятор или подключите телефон с включённой отладкой по USB. Проверьте, что устройство видно: `adb devices`.

</details>

<details>
<summary>Espresso-тесты иногда падают без причины</summary>

Отключите анимации на устройстве (см. раздел «Тесты»). Также убедитесь, что экран эмулятора разблокирован.

</details>

<details>
<summary>Unit-тест на форматирование падает на моём телефоне</summary>

В проекте используется фиксированная локаль `Locale.US`. Если вы заменили её на `Locale.getDefault()`, результат зависит от языка устройства, и тест нужно подстроить.

</details>

## Лицензия

Проект распространяется по лицензии.

## Автор

Ваше имя — [Polina153](https://github.com/Polina153)
