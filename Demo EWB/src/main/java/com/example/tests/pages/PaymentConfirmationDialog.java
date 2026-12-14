// @autemos pageObject=PaymentConfirmationDialog generator=2
package com.example.tests.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.SelectOption;

//Demo

public class PaymentConfirmationDialog  {
    private final Page page;

    public Locator yesButton;

    public PaymentConfirmationDialog(Page page)  {
        this.page = page;
        // @autemos pageObjectField=yesButton
        this.yesButton = page.locator("//*[@resource-id='android:id/button1' or @text='Yes']");
    }

    public void clickYesButton()  {
        yesButton.click();
    }

    public boolean isYesButtonEnabled()  {
        return yesButton.isEnabled();
    }
}