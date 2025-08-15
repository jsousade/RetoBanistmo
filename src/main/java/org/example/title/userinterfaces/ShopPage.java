package org.example.title.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

public class ShopPage {
    public static final Target TXT_CURSO_JS = Target.the("Text of Functional Programming in JS  course")
            .locatedBy("//a[contains(., 'Add to basket') and contains(@data-product_id, '170')]");
    public static final Target TXT_CURSO_HTML = Target.the("Text of HTML5 Forms course")
            .locatedBy("//a[contains(., 'Add to basket') and contains(@data-product_id, '181')]");
    public static final Target TXT_SHOPPING_CART = Target.the("Text of Shopping Cart Section")
            .locatedBy("//a[contains(@class, 'wpmenucart-contents') and contains(@href, 'https://practice.automationtesting.in/basket/')]");
    public static final Target TXT_TITLE_COURSE_JS = Target.the("Title of Functional Programming in JS course")
            .locatedBy("//h3[contains(., 'Functional Programming in JS')]");

}
