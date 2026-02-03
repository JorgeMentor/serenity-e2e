package com.jorgito.qa.ui;

import net.serenitybdd.screenplay.targets.Target;

public class DemoblazePage {
    public static final Target HOME = Target.the("home").locatedBy("#nava");
    public static final Target CART_LINK = Target.the("cart link").locatedBy("#cartur");

    public static Target productLinkByName(String name) {
        return Target.the("product " + name).locatedBy("//a[@class='hrefch' and contains(.,'" + name + "')]");
    }

    public static final Target ADD_TO_CART = Target.the("add to cart").locatedBy("//a[contains(.,'Add to cart')]");
    public static final Target PLACE_ORDER = Target.the("place order").locatedBy("//button[contains(.,'Place Order')]");

    public static final Target NAME = Target.the("name").locatedBy("#name");
    public static final Target COUNTRY = Target.the("country").locatedBy("#country");
    public static final Target CITY = Target.the("city").locatedBy("#city");
    public static final Target CARD = Target.the("card").locatedBy("#card");
    public static final Target MONTH = Target.the("month").locatedBy("#month");
    public static final Target YEAR = Target.the("year").locatedBy("#year");

    public static final Target PURCHASE = Target.the("purchase").locatedBy("//button[contains(.,'Purchase')]");
    public static final Target CONFIRM_TITLE = Target.the("confirm title").locatedBy("//h2[contains(.,'Thank you')]");
    public static final Target OK = Target.the("ok").locatedBy("//button[contains(.,'OK')]");
}