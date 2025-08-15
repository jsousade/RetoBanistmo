package org.example.title.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

public class BasketPage {
    public static final Target BTN_REMOVE_COURSE = Target.the("Button to remove Course")
            .locatedBy("//a[contains(@class, 'remove') and contains(@data-product_id, '170')]");
    public static final Target TXT_TOTAL_PRICES = Target.the("Price of courses")
            .locatedBy("//h2[contains(., 'Basket Totals')]");
    public static final Target TXT_TOTAL = Target.the("Price to pay")
            .locatedBy("//strong//span[contains(@class, 'woocommerce-Price-amount amount')]");


}
