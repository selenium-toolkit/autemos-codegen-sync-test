// @autemos pageObject=LoginPage generator=2
package com.example.tests.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.SelectOption;

//Demo

public class LoginPage  {
    private final Page page;

    public Locator passwordField;

    public Locator passwordTextField;

    public Locator usernameTextField;

    public Locator loginButton;

    public Locator usernameField;

    public Locator usernameInputAlt;

    public Locator usernameInputXpath;

    public Locator usernameFieldFull;

    public Locator usernameInput;

    public Locator passwordInput;

    public Locator signInButton;

    public LoginPage(Page page)  {
        this.page = page;
        // @autemos pageObjectField=passwordField
        this.passwordField = page.locator("//*[@resource-id='com.experitest.ExperiBank:id/passwordTextField']");
        // @autemos pageObjectField=passwordTextField
        this.passwordTextField = page.locator("//*[@resource-id='com.experitest.ExperiBank:id/passwordTextField']");
        // @autemos pageObjectField=usernameTextField
        this.usernameTextField = page.locator("//*[@resource-id='com.experitest.ExperiBank:id/usernameTextField']");
        // @autemos pageObjectField=loginButton
        this.loginButton = page.locator("//*[@resource-id='com.experitest.ExperiBank:id/loginButton']");
        // @autemos pageObjectField=usernameField
        this.usernameField = page.locator("//*[@resource-id='com.experitest.ExperiBank:id/usernameTextField']");
        // @autemos pageObjectField=usernameInputAlt
        this.usernameInputAlt = page.locator("input[name='username']");
        // @autemos pageObjectField=usernameInputXpath
        this.usernameInputXpath = page.locator("//input[@id='username']");
        // @autemos pageObjectField=usernameFieldFull
        this.usernameFieldFull = page.locator("form#login input#username");
        // @autemos pageObjectField=usernameInput
        this.usernameInput = page.locator("[data-testid=\"input-username\"]");
        // @autemos pageObjectField=passwordInput
        this.passwordInput = page.locator("[data-testid=\"input-password\"]");
        // @autemos pageObjectField=signInButton
        this.signInButton = page.locator("[data-testid=\"button-submit\"]");
    }

    public void typePasswordField(String text)  {
        passwordField.fill(text);
    }

    public String getPasswordFieldValue()  {
        return passwordField.inputValue();
    }

    public void clearPasswordField()  {
        passwordField.clear();
    }

    public void typePasswordTextField(String text)  {
        passwordTextField.fill(text);
    }

    public String getPasswordTextFieldValue()  {
        return passwordTextField.inputValue();
    }

    public void clearPasswordTextField()  {
        passwordTextField.clear();
    }

    public void typeUsernameTextField(String text)  {
        usernameTextField.fill(text);
    }

    public String getUsernameTextFieldValue()  {
        return usernameTextField.inputValue();
    }

    public void clearUsernameTextField()  {
        usernameTextField.clear();
    }

    public void clickLoginButton()  {
        loginButton.click();
    }

    public boolean isLoginButtonEnabled()  {
        return loginButton.isEnabled();
    }

    public void typeUsernameField(String text)  {
        usernameField.fill(text);
    }

    public String getUsernameFieldValue()  {
        return usernameField.inputValue();
    }

    public void clearUsernameField()  {
        usernameField.clear();
    }

    public void typeUsernameInputAlt(String text)  {
        usernameInputAlt.fill(text);
    }

    public String getUsernameInputAltValue()  {
        return usernameInputAlt.inputValue();
    }

    public void clearUsernameInputAlt()  {
        usernameInputAlt.clear();
    }

    public void typeUsernameInputXpath(String text)  {
        usernameInputXpath.fill(text);
    }

    public String getUsernameInputXpathValue()  {
        return usernameInputXpath.inputValue();
    }

    public void clearUsernameInputXpath()  {
        usernameInputXpath.clear();
    }

    public void typeUsernameFieldFull(String text)  {
        usernameFieldFull.fill(text);
    }

    public String getUsernameFieldFullValue()  {
        return usernameFieldFull.inputValue();
    }

    public void clearUsernameFieldFull()  {
        usernameFieldFull.clear();
    }

    public void typeUsernameInput(String text)  {
        usernameInput.fill(text);
    }

    public String getUsernameInputValue()  {
        return usernameInput.inputValue();
    }

    public void clearUsernameInput()  {
        usernameInput.clear();
    }

    public void typePasswordInput(String text)  {
        passwordInput.fill(text);
    }

    public String getPasswordInputValue()  {
        return passwordInput.inputValue();
    }

    public void clearPasswordInput()  {
        passwordInput.clear();
    }

    public void clickSignInButton()  {
        signInButton.click();
    }

    public boolean isSignInButtonEnabled()  {
        return signInButton.isEnabled();
    }
}