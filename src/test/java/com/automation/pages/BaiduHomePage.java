package com.automation.pages;

import com.automation.config.DriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BaiduHomePage {

    private static final String HOME_URL = "https://www.baidu.com/";
    private static final By SEARCH_INPUT = By.id("kw");
    private static final By SEARCH_BUTTON = By.id("su");
    private final WebDriver driver;
    private final WebDriverWait wait;

    public BaiduHomePage() {
        this.driver = DriverManager.getDriver();
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public BaiduHomePage open() {
        driver.get(HOME_URL);
        wait.until(ExpectedConditions.visibilityOfElementLocated(SEARCH_INPUT));
        return this;
    }

    public boolean isSearchBoxVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(SEARCH_INPUT)).isDisplayed();
    }

    public boolean isSearchButtonVisible() {
        WebElement button = wait.until(ExpectedConditions.visibilityOfElementLocated(SEARCH_BUTTON));
        return button.isDisplayed() && button.isEnabled();
    }

    public boolean pageTitleContains(String text) {
        wait.until(ExpectedConditions.not(ExpectedConditions.titleIs("")));
        return driver.getTitle().contains(text);
    }

    public String getSearchBoxValue() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(SEARCH_INPUT)).getAttribute("value");
    }

    public BaiduHomePage typeKeyword(String keyword) {
        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(SEARCH_INPUT));
        input.clear();
        input.sendKeys(keyword);
        return this;
    }

    public BaiduSearchResultsPage clickSearch() {
        wait.until(ExpectedConditions.elementToBeClickable(SEARCH_BUTTON)).click();
        return new BaiduSearchResultsPage();
    }

    public BaiduSearchResultsPage searchByEnter(String keyword) {
        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(SEARCH_INPUT));
        input.clear();
        input.sendKeys(keyword);
        input.sendKeys(Keys.ENTER);
        return new BaiduSearchResultsPage();
    }

    public BaiduSearchResultsPage search(String keyword) {
        typeKeyword(keyword);
        return clickSearch();
    }

    public BaiduHomePage clearSearchBox() {
        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(SEARCH_INPUT));
        input.clear();
        return this;
    }
}
