// @autemos pageObject=CountryListPage generator=2
package com.example.tests.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.SelectOption;

//Demo

public class CountryListPage  {
    private final Page page;

    public Locator switzerlandOption;

    public CountryListPage(Page page)  {
        this.page = page;
        // @autemos pageObjectField=switzerlandOption
        this.switzerlandOption = page.locator("//*[@text='Switzerland']");
    }

    public void clickSwitzerlandOption()  {
        switzerlandOption.click();
    }
}