package com.aicourse.saucedemo.tests;

import com.aicourse.saucedemo.base.BaseTest;
import com.aicourse.saucedemo.pages.LoginPage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class CartTest extends BaseTest {

    private static final String ITEM_NAME = "Sauce Labs Backpack";

    @Test
    @DisplayName("Добавление товара в корзину")
    void shouldAddItemToCart() {
        var inventoryPage = new LoginPage()
                .openPage()
                .loginAs(config.getUsername(), config.getPassword())
                .shouldBeOpened()
                .addItemByName(ITEM_NAME);

        assertThat(inventoryPage.getCartBadgeCount()).isEqualTo("1");

        inventoryPage
                .openCart()
                .shouldBeOpened()
                .shouldContainItem(ITEM_NAME);
    }
}
