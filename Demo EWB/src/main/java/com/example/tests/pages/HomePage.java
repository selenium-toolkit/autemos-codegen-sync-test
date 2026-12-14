// @autemos pageObject=HomePage generator=2
package com.example.tests.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.SelectOption;

//Demo

public class HomePage  {
    private final Page page;

    public Locator eBankingLink;

    public Locator acceptCookiesButton;

    public Locator makePaymentButton;

    public Locator searchBox;

    public Locator searchQueryInput;

    public Locator searchBoxFocus;

    public Locator finanzassistentLink;

    public Locator jsonPlaceholderHeading;

    public Locator jsonPlaceholderLink;

    public Locator cookieConsentButton;

    public Locator mehrZuKreditenLink;

    public Locator immobilienwertRechnerLink;

    public Locator financingButton;

    public Locator inputField;

    public Locator Combination Pliers ABCDE$14.15;

    public Locator imgElement;

    public Locator searchInput;

    public Locator combinationPliersImage;

    public Locator myAccountLink;

    public Locator combinationPliersLink;

    public Locator pliersFilterCheckbox;

    public Locator toggleNavigation;

    public Locator nextButton;

    public Locator pliersCategoryCheckbox;

    public Locator toggleNavButton;

    public Locator page3Button;

    public Locator page4Button;

    public Locator page6Button;

    public Locator ecoFriendlyFilterCheckbox;

    public Locator cartLink;

    public Locator resetSearchButton;

    public Locator page2Button;

    public Locator ecoFilterCheckbox;

    public Locator ecoFilterCheckboxUncheck;

    public Locator paginationNextButton;

    public Locator searchResetButton;

    public Locator pliersHeading;

    public Locator combinationPliersHeading;

    public Locator contactLink;

    public Locator contactSectionLink;

    public HomePage(Page page)  {
        this.page = page;
        // @autemos pageObjectField=eBankingLink
        this.eBankingLink = page.locator("xpath=//a[contains(.,'E-Banking')]");
        // @autemos pageObjectField=acceptCookiesButton
        this.acceptCookiesButton = page.locator("#btn-accept-banner");
        // @autemos pageObjectField=makePaymentButton
        this.makePaymentButton = page.locator("//*[@resource-id='com.experitest.ExperiBank:id/makePaymentButton']");
        // @autemos pageObjectField=searchBox
        this.searchBox = page.locator("#APjFqb");
        // @autemos pageObjectField=searchQueryInput
        this.searchQueryInput = page.locator("#search-query");
        // @autemos pageObjectField=searchBoxFocus
        this.searchBoxFocus = page.locator("#search-query");
        // @autemos pageObjectField=finanzassistentLink
        this.finanzassistentLink = page.locator("#navigation a[href='#/finance-manager/dashboard']");
        // @autemos pageObjectField=jsonPlaceholderHeading
        this.jsonPlaceholderHeading = page.locator("xpath=//a[contains(normalize-space(), 'JSONPlaceholder')]");
        // @autemos pageObjectField=jsonPlaceholderLink
        this.jsonPlaceholderLink = page.locator("xpath=//a[contains(normalize-space(), 'JSONPlaceholder')]");
        // @autemos pageObjectField=cookieConsentButton
        this.cookieConsentButton = page.locator("text=Ich bin einverstanden");
        // @autemos pageObjectField=mehrZuKreditenLink
        this.mehrZuKreditenLink = page.locator("xpath=//a[contains(normalize-space(), 'Mehr zu Krediten')]");
        // @autemos pageObjectField=immobilienwertRechnerLink
        this.immobilienwertRechnerLink = page.locator("xpath=//a[contains(normalize-space(), 'Immobilienwert-Rechner')]");
        // @autemos pageObjectField=financingButton
        this.financingButton = page.locator("xpath=//button[contains(.,'Financing')]");
        // @autemos pageObjectField=inputField
        this.inputField = page.locator("[name=\"category_id\"]");
        // @autemos pageObjectField=Combination Pliers ABCDE$14.15
        this.Combination Pliers ABCDE$14.15 = page.locator("html > body > app-root > div:nth-of-type(2) > app-overview > div:nth-of-type(3) > div:nth-of-type(2) > div:nth-of-type(1) > a:nth-of-type(1) > div:nth-of-type(1) > img");
        // @autemos pageObjectField=imgElement
        this.imgElement = page.locator("html > body > app-root > div:nth-of-type(2) > app-overview > div:nth-of-type(3) > div:nth-of-type(2) > div:nth-of-type(1) > a:nth-of-type(1) > div:nth-of-type(1) > img");
        // @autemos pageObjectField=searchInput
        this.searchInput = page.locator("input[name=\"q\"]");
        // @autemos pageObjectField=combinationPliersImage
        this.combinationPliersImage = page.locator("img.card-img-top:nth-of-type(1)");
        // @autemos pageObjectField=myAccountLink
        this.myAccountLink = page.locator("a[href*='my-account']");
        // @autemos pageObjectField=combinationPliersLink
        this.combinationPliersLink = page.locator("[data-test=\"product-name\"]");
        // @autemos pageObjectField=pliersFilterCheckbox
        this.pliersFilterCheckbox = page.locator("[data-test=\"category-01KHVQTAVN7ZKMFZHZDVY92D8C\"]");
        // @autemos pageObjectField=toggleNavigation
        this.toggleNavigation = page.locator("[aria-label=\"Toggle navigation\"]");
        // @autemos pageObjectField=nextButton
        this.nextButton = page.locator("[aria-label=\"Next\"]");
        // @autemos pageObjectField=pliersCategoryCheckbox
        this.pliersCategoryCheckbox = page.locator("[data-test=\"category-01KHVYNWZB0B575WW56FVCDTKC\"]");
        // @autemos pageObjectField=toggleNavButton
        this.toggleNavButton = page.locator("[aria-label=\"Toggle navigation\"]");
        // @autemos pageObjectField=page3Button
        this.page3Button = page.locator("[aria-label=\"Page-3\"]");
        // @autemos pageObjectField=page4Button
        this.page4Button = page.locator("[aria-label=\"Page-4\"]");
        // @autemos pageObjectField=page6Button
        this.page6Button = page.locator("[aria-label=\"Page-6\"]");
        // @autemos pageObjectField=ecoFriendlyFilterCheckbox
        this.ecoFriendlyFilterCheckbox = page.locator("[data-test=\"eco-friendly-filter\"]");
        // @autemos pageObjectField=cartLink
        this.cartLink = page.locator("[data-test=\"nav-cart\"]");
        // @autemos pageObjectField=resetSearchButton
        this.resetSearchButton = page.locator("[data-test=\"search-reset\"]");
        // @autemos pageObjectField=page2Button
        this.page2Button = page.locator("[aria-label=\"Page-2\"]");
        // @autemos pageObjectField=ecoFilterCheckbox
        this.ecoFilterCheckbox = page.locator("[data-test=\"eco-friendly-filter\"]");
        // @autemos pageObjectField=ecoFilterCheckboxUncheck
        this.ecoFilterCheckboxUncheck = page.locator("[data-test=\"eco-friendly-filter\"]");
        // @autemos pageObjectField=paginationNextButton
        this.paginationNextButton = page.locator("[aria-label=\"Next\"]");
        // @autemos pageObjectField=searchResetButton
        this.searchResetButton = page.locator("[data-test=\"search-reset\"]");
        // @autemos pageObjectField=pliersHeading
        this.pliersHeading = page.locator("xpath=//h5[@data-test=\"product-name\" and contains(text(),\"Pliers\")]");
        // @autemos pageObjectField=combinationPliersHeading
        this.combinationPliersHeading = page.locator("xpath=//h5[@data-test=\"product-name\" and contains(text(),'Combination Pliers')]");
        // @autemos pageObjectField=contactLink
        this.contactLink = page.locator("xpath=//a[contains(.,'Contact')]");
        // @autemos pageObjectField=contactSectionLink
        this.contactSectionLink = page.locator("//*[@id=\"main\"]/div[1]/div[1]/div/div/div/div/div/div[1]/div[7]/a/div/p");
    }

    public void clickEBankingLink()  {
        eBankingLink.click();
    }

    public String getEBankingLinkText()  {
        return eBankingLink.innerText();
    }

    public String getEBankingLinkHref()  {
        return eBankingLink.getAttribute("href");
    }

    public void clickAcceptCookiesButton()  {
        acceptCookiesButton.click();
    }

    public boolean isAcceptCookiesButtonEnabled()  {
        return acceptCookiesButton.isEnabled();
    }

    public void clickMakePaymentButton()  {
        makePaymentButton.click();
    }

    public boolean isMakePaymentButtonEnabled()  {
        return makePaymentButton.isEnabled();
    }

    public void typeSearchBox(String text)  {
        searchBox.fill(text);
    }

    public String getSearchBoxValue()  {
        return searchBox.inputValue();
    }

    public void clearSearchBox()  {
        searchBox.clear();
    }

    public void typeSearchQueryInput(String text)  {
        searchQueryInput.fill(text);
    }

    public String getSearchQueryInputValue()  {
        return searchQueryInput.inputValue();
    }

    public void clearSearchQueryInput()  {
        searchQueryInput.clear();
    }

    public void typeSearchBoxFocus(String text)  {
        searchBoxFocus.fill(text);
    }

    public String getSearchBoxFocusValue()  {
        return searchBoxFocus.inputValue();
    }

    public void clearSearchBoxFocus()  {
        searchBoxFocus.clear();
    }

    public void clickFinanzassistentLink()  {
        finanzassistentLink.click();
    }

    public String getFinanzassistentLinkText()  {
        return finanzassistentLink.innerText();
    }

    public String getFinanzassistentLinkHref()  {
        return finanzassistentLink.getAttribute("href");
    }

    public String getJsonPlaceholderHeadingText()  {
        return jsonPlaceholderHeading.innerText();
    }

    public boolean isJsonPlaceholderHeadingDisplayed()  {
        return jsonPlaceholderHeading.isVisible();
    }

    public void clickJsonPlaceholderLink()  {
        jsonPlaceholderLink.click();
    }

    public String getJsonPlaceholderLinkText()  {
        return jsonPlaceholderLink.innerText();
    }

    public String getJsonPlaceholderLinkHref()  {
        return jsonPlaceholderLink.getAttribute("href");
    }

    public void clickCookieConsentButton()  {
        cookieConsentButton.click();
    }

    public boolean isCookieConsentButtonEnabled()  {
        return cookieConsentButton.isEnabled();
    }

    public void clickMehrZuKreditenLink()  {
        mehrZuKreditenLink.click();
    }

    public String getMehrZuKreditenLinkText()  {
        return mehrZuKreditenLink.innerText();
    }

    public String getMehrZuKreditenLinkHref()  {
        return mehrZuKreditenLink.getAttribute("href");
    }

    public void clickImmobilienwertRechnerLink()  {
        immobilienwertRechnerLink.click();
    }

    public String getImmobilienwertRechnerLinkText()  {
        return immobilienwertRechnerLink.innerText();
    }

    public String getImmobilienwertRechnerLinkHref()  {
        return immobilienwertRechnerLink.getAttribute("href");
    }

    public void clickFinancingButton()  {
        financingButton.click();
    }

    public boolean isFinancingButtonEnabled()  {
        return financingButton.isEnabled();
    }

    public void typeInputField(String text)  {
        inputField.fill(text);
    }

    public String getInputFieldValue()  {
        return inputField.inputValue();
    }

    public void clearInputField()  {
        inputField.clear();
    }

    public String getCombination Pliers ABCDE$14.15Text()  {
        return Combination Pliers ABCDE$14.15.innerText();
    }

    public boolean isCombination Pliers ABCDE$14.15Displayed()  {
        return Combination Pliers ABCDE$14.15.isVisible();
    }

    public void typeImgElement(String text)  {
        imgElement.fill(text);
    }

    public String getImgElementValue()  {
        return imgElement.inputValue();
    }

    public void clearImgElement()  {
        imgElement.clear();
    }

    public void typeSearchInput(String text)  {
        searchInput.fill(text);
    }

    public String getSearchInputValue()  {
        return searchInput.inputValue();
    }

    public void clearSearchInput()  {
        searchInput.clear();
    }

    public void clickMyAccountLink()  {
        myAccountLink.click();
    }

    public String getMyAccountLinkText()  {
        return myAccountLink.innerText();
    }

    public String getMyAccountLinkHref()  {
        return myAccountLink.getAttribute("href");
    }

    public void clickCombinationPliersLink()  {
        combinationPliersLink.click();
    }

    public String getCombinationPliersLinkText()  {
        return combinationPliersLink.innerText();
    }

    public String getCombinationPliersLinkHref()  {
        return combinationPliersLink.getAttribute("href");
    }

    public void clickToggleNavigation()  {
        toggleNavigation.click();
    }

    public String getToggleNavigationText()  {
        return toggleNavigation.innerText();
    }

    public String getToggleNavigationHref()  {
        return toggleNavigation.getAttribute("href");
    }

    public void clickNextButton()  {
        nextButton.click();
    }

    public boolean isNextButtonEnabled()  {
        return nextButton.isEnabled();
    }

    public void clickToggleNavButton()  {
        toggleNavButton.click();
    }

    public boolean isToggleNavButtonEnabled()  {
        return toggleNavButton.isEnabled();
    }

    public void clickPage3Button()  {
        page3Button.click();
    }

    public boolean isPage3ButtonEnabled()  {
        return page3Button.isEnabled();
    }

    public void clickPage4Button()  {
        page4Button.click();
    }

    public boolean isPage4ButtonEnabled()  {
        return page4Button.isEnabled();
    }

    public void clickPage6Button()  {
        page6Button.click();
    }

    public boolean isPage6ButtonEnabled()  {
        return page6Button.isEnabled();
    }

    public void clickCartLink()  {
        cartLink.click();
    }

    public String getCartLinkText()  {
        return cartLink.innerText();
    }

    public String getCartLinkHref()  {
        return cartLink.getAttribute("href");
    }

    public void clickResetSearchButton()  {
        resetSearchButton.click();
    }

    public boolean isResetSearchButtonEnabled()  {
        return resetSearchButton.isEnabled();
    }

    public void clickPage2Button()  {
        page2Button.click();
    }

    public boolean isPage2ButtonEnabled()  {
        return page2Button.isEnabled();
    }

    public void clickPaginationNextButton()  {
        paginationNextButton.click();
    }

    public boolean isPaginationNextButtonEnabled()  {
        return paginationNextButton.isEnabled();
    }

    public void clickSearchResetButton()  {
        searchResetButton.click();
    }

    public boolean isSearchResetButtonEnabled()  {
        return searchResetButton.isEnabled();
    }

    public String getPliersHeadingText()  {
        return pliersHeading.innerText();
    }

    public boolean isPliersHeadingDisplayed()  {
        return pliersHeading.isVisible();
    }

    public String getCombinationPliersHeadingText()  {
        return combinationPliersHeading.innerText();
    }

    public boolean isCombinationPliersHeadingDisplayed()  {
        return combinationPliersHeading.isVisible();
    }

    public void clickContactLink()  {
        contactLink.click();
    }

    public String getContactLinkText()  {
        return contactLink.innerText();
    }

    public String getContactLinkHref()  {
        return contactLink.getAttribute("href");
    }

    public void clickContactSectionLink()  {
        contactSectionLink.click();
    }

    public String getContactSectionLinkText()  {
        return contactSectionLink.innerText();
    }

    public String getContactSectionLinkHref()  {
        return contactSectionLink.getAttribute("href");
    }
}