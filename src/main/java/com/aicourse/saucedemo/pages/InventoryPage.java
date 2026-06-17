package com.aicourse.saucedemo.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;

public class InventoryPage {

    private final SelenideElement pageTitle = $(".title");
    private final SelenideElement inventoryList = $(".inventory_list");
    private final SelenideElement cartLink = $(".shopping_cart_link");
    private final ElementsCollection inventoryItems = $$(".inventory_item");

    public InventoryPage shouldBeOpened() {
        pageTitle.shouldHave(text("Products"));
        inventoryList.shouldBe(visible);
        return this;
    }

    public InventoryPage addItemByName(String itemName) {
        inventoryItems.findBy(text(itemName))
                .$(".btn_inventory")
                .click();
        return this;
    }

    public CartPage openCart() {
        cartLink.click();
        return new CartPage();
    }

    public String getCartBadgeCount() {
        return cartLink.$(".shopping_cart_badge").getText();
    }
}
