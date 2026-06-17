package com.aicourse.saucedemo.tests;

import com.aicourse.saucedemo.base.BaseTest;
import com.aicourse.saucedemo.pages.LoginPage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class LoginTest extends BaseTest {

    @Test
    @DisplayName("Успешный вход под standard_user")
    void shouldLoginSuccessfully() {
        new LoginPage()
                .openPage()
                .loginAs(config.getUsername(), config.getPassword())
                .shouldBeOpened();
    }

    @Test
    @DisplayName("Ошибка при неверном пароле")
    void shouldShowErrorForInvalidPassword() {
        new LoginPage()
                .openPage()
                .loginWithCredentials(config.getUsername(), "wrong_password")
                .shouldShowError("Epic sadface: Username and password do not match any user in this service");
    }

    @Test
    @DisplayName("Заблокированный пользователь не может войти")
    void shouldBlockLockedOutUser() {
        new LoginPage()
                .openPage()
                .loginWithCredentials(config.getLockedUsername(), config.getPassword())
                .shouldShowError("Epic sadface: Sorry, this user has been locked out.");
    }
}
