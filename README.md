# SauceDemo E2E Tests

End-to-end автотесты для [SauceDemo](https://www.saucedemo.com/) на **Java 17**, **Maven**, **Selenide**, **JUnit 5**.

## Стек

- Selenide 7.x
- JUnit 5
- AssertJ
- Logback
- Properties-файлы для конфигурации (без Spring)

## Структура

```
src/main/java/com/aicourse/saucedemo/
  config/TestConfig.java       — чтение настроек
  pages/LoginPage.java         — страница логина
  pages/InventoryPage.java     — каталог товаров
  pages/CartPage.java          — корзина
  pages/HeaderMenu.java        — меню и logout

src/main/resources/
  config.properties            — базовые настройки

src/test/java/com/aicourse/saucedemo/
  base/BaseTest.java           — настройка Selenide
  tests/LoginTest.java           — тесты входа
  tests/LogoutTest.java          — тест выхода
  tests/CartTest.java            — тест корзины
```

## Demo-учётки

| Пользователь | Пароль | Назначение |
|--------------|--------|------------|
| `standard_user` | `secret_sauce` | основной happy path |
| `locked_out_user` | `secret_sauce` | заблокированный пользователь |

## Настройки

Файл `src/main/resources/config.properties`:

| Ключ | Описание |
|------|----------|
| `base.url` | URL приложения |
| `browser` | `chrome` / `firefox` |
| `headless` | `true` / `false` |
| `timeout.ms` | таймаут элементов |
| `username` / `password` | учётные данные |
| `locked.username` | заблокированный пользователь |

Локальные переопределения: скопируйте `config-local.properties.example` в  
`src/main/resources/config-local.properties`.

Приоритет: **system properties** > **config-local.properties** > **config.properties**

## Запуск

```powershell
cd "C:\AI course"
$env:JAVA_HOME = "C:\Users\User\javarush\sdk\jdk17.0.11_9"
& ".\.tools\apache-maven-3.9.9\bin\mvn.cmd" test
```

Опционально:

```powershell
& ".\.tools\apache-maven-3.9.9\bin\mvn.cmd" test -Dheadless=false
& ".\.tools\apache-maven-3.9.9\bin\mvn.cmd" test -Dtest=LoginTest
```

## Требования

- JDK 17+
- Maven 3.9+ (или локальный Maven в `.tools/`)
- Google Chrome (для `browser=chrome`)

## Тесты

| Тест | Сценарий |
|------|----------|
| `LoginTest.shouldLoginSuccessfully` | успешный вход |
| `LoginTest.shouldShowErrorForInvalidPassword` | неверный пароль |
| `LoginTest.shouldBlockLockedOutUser` | заблокированный пользователь |
| `LogoutTest.shouldLogoutSuccessfully` | выход из системы |
| `CartTest.shouldAddItemToCart` | добавление товара в корзину |
