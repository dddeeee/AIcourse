package com.aicourse.saucedemo.pages;

import com.codeborne.selenide.ElementsCollection;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;

public class CartPage {

    private final ElementsCollection cartItems = $$(".cart_item");

    public CartPage shouldBeOpened() {
        $(".cart_list").shouldBe(visible);
        return this;
    }

    public CartPage shouldContainItem(String itemName) {
        cartItems.findBy(text(itemName)).shouldBe(visible);
        return this;
    }
}
