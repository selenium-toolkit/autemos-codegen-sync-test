// @autemos pageObject=DashboardPage generator=2
package com.example.tests.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.SelectOption;

//Demo

public class DashboardPage  {
    private final Page page;

    public Locator welcomeText;

    public Locator availableBalanceCard;

    public DashboardPage(Page page)  {
        this.page = page;
        // @autemos pageObjectField=welcomeText
        this.welcomeText = page.locator("[data-testid=\"text-welcome\"]");
        // @autemos pageObjectField=availableBalanceCard
        this.availableBalanceCard = page.locator("xpath=//*[contains(normalize-space(.), 'Available Balance') and contains(normalize-space(.), '$0.00')]");
    }

    public void typeWelcomeText(String text)  {
        welcomeText.fill(text);
    }

    public String getWelcomeTextValue()  {
        return welcomeText.inputValue();
    }

    public void clearWelcomeText()  {
        welcomeText.clear();
    }
}