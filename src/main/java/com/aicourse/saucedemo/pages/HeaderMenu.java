package com.aicourse.saucedemo.pages;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;

public class HeaderMenu {

    public LoginPage logout() {
        $("#react-burger-menu-btn").shouldBe(visible).click();
        $("#logout_sidebar_link").shouldBe(visible).click();
        return new LoginPage();
    }
}
