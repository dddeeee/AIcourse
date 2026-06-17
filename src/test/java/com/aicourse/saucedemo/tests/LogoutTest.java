package com.aicourse.saucedemo.tests;

import com.aicourse.saucedemo.base.BaseTest;
import com.aicourse.saucedemo.pages.HeaderMenu;
import com.aicourse.saucedemo.pages.LoginPage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class LogoutTest extends BaseTest {

    @Test
    @DisplayName("Выход из системы возвращает на страницу логина")
    void shouldLogoutSuccessfully() {
        new LoginPage()
                .openPage()
                .loginAs(config.getUsername(), config.getPassword())
                .shouldBeOpened();

        new HeaderMenu()
                .logout()
                .shouldBeOpened();
    }
}
