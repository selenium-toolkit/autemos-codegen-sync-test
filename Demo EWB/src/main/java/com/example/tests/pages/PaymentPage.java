// @autemos pageObject=PaymentPage generator=2
package com.example.tests.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.SelectOption;

//Demo

public class PaymentPage  {
    private final Page page;

    public Locator countryButton;

    public Locator phoneTextField;

    public Locator nameTextField;

    public Locator amountTextField;

    public Locator phoneField;

    public Locator nameField;

    public Locator countrySelectButton;

    public Locator amountField;

    public Locator sendPaymentButton;

    public PaymentPage(Page page)  {
        this.page = page;
        // @autemos pageObjectField=countryButton
        this.countryButton = page.locator("//*[@resource-id='com.experitest.ExperiBank:id/countryButton']");
        // @autemos pageObjectField=phoneTextField
        this.phoneTextField = page.locator("//*[@resource-id='com.experitest.ExperiBank:id/phoneTextField']");
        // @autemos pageObjectField=nameTextField
        this.nameTextField = page.locator("//*[@resource-id='com.experitest.ExperiBank:id/nameTextField']");
        // @autemos pageObjectField=amountTextField
        this.amountTextField = page.locator("//*[@resource-id='com.experitest.ExperiBank:id/amountTextField']");
        // @autemos pageObjectField=phoneField
        this.phoneField = page.locator("//*[@resource-id='com.experitest.ExperiBank:id/phoneTextField']");
        // @autemos pageObjectField=nameField
        this.nameField = page.locator("//*[@resource-id='com.experitest.ExperiBank:id/nameTextField']");
        // @autemos pageObjectField=countrySelectButton
        this.countrySelectButton = page.locator("//*[@resource-id=\"com.experitest.ExperiBank:id/countryButton\"]");
        // @autemos pageObjectField=amountField
        this.amountField = page.locator("//*[@resource-id='com.experitest.ExperiBank:id/amountTextField']");
        // @autemos pageObjectField=sendPaymentButton
        this.sendPaymentButton = page.locator("//*[@text='Send Payment' or @resource-id='com.experitest.ExperiBank:id/sendPaymentButton']");
    }

    public void clickCountryButton()  {
        countryButton.click();
    }

    public boolean isCountryButtonEnabled()  {
        return countryButton.isEnabled();
    }

    public void typePhoneTextField(String text)  {
        phoneTextField.fill(text);
    }

    public String getPhoneTextFieldValue()  {
        return phoneTextField.inputValue();
    }

    public void clearPhoneTextField()  {
        phoneTextField.clear();
    }

    public void typeNameTextField(String text)  {
        nameTextField.fill(text);
    }

    public String getNameTextFieldValue()  {
        return nameTextField.inputValue();
    }

    public void clearNameTextField()  {
        nameTextField.clear();
    }

    public void typeAmountTextField(String text)  {
        amountTextField.fill(text);
    }

    public String getAmountTextFieldValue()  {
        return amountTextField.inputValue();
    }

    public void clearAmountTextField()  {
        amountTextField.clear();
    }

    public void typePhoneField(String text)  {
        phoneField.fill(text);
    }

    public String getPhoneFieldValue()  {
        return phoneField.inputValue();
    }

    public void clearPhoneField()  {
        phoneField.clear();
    }

    public void typeNameField(String text)  {
        nameField.fill(text);
    }

    public String getNameFieldValue()  {
        return nameField.inputValue();
    }

    public void clearNameField()  {
        nameField.clear();
    }

    public void clickCountrySelectButton()  {
        countrySelectButton.click();
    }

    public boolean isCountrySelectButtonEnabled()  {
        return countrySelectButton.isEnabled();
    }

    public void typeAmountField(String text)  {
        amountField.fill(text);
    }

    public String getAmountFieldValue()  {
        return amountField.inputValue();
    }

    public void clearAmountField()  {
        amountField.clear();
    }

    public void clickSendPaymentButton()  {
        sendPaymentButton.click();
    }

    public boolean isSendPaymentButtonEnabled()  {
        return sendPaymentButton.isEnabled();
    }
}