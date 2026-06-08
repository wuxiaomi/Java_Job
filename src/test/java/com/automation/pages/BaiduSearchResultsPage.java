package com.automation.pages;

import com.automation.config.DriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BaiduSearchResultsPage {

    private static final By SEARCH_INPUT = By.id("kw");
    private static final By SEARCH_BUTTON = By.id("su");
    private static final By RESULTS_CONTAINER = By.cssSelector("#content_left, .result, .c-container");

    private final WebDriver driver;
    private final WebDriverWait wait;

    public BaiduSearchResultsPage() {
        this.driver = DriverManager.getDriver();
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        wait.until(ExpectedConditions.or(
                ExpectedConditions.urlContains("/s?"),
                ExpectedConditions.urlContains("wd=")
        ));
    }

    public boolean hasResultsContainer() {
        return !driver.findElements(RESULTS_CONTAINER).isEmpty();
    }

    public boolean bodyContainsKeyword(String keyword) {
        wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("body")));
        return driver.findElement(By.tagName("body")).getText().contains(keyword);
    }

    public boolean searchBoxIsVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(SEARCH_INPUT)).isDisplayed();
    }

    public String getSearchBoxValue() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(SEARCH_INPUT)).getAttribute("value");
    }

    public BaiduSearchResultsPage searchAgain(String keyword) {
        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(SEARCH_INPUT));
        input.clear();
        input.sendKeys(keyword);
        wait.until(ExpectedConditions.elementToBeClickable(SEARCH_BUTTON)).click();
        wait.until(ExpectedConditions.or(
                ExpectedConditions.urlContains("wd="),
                ExpectedConditions.presenceOfElementLocated(RESULTS_CONTAINER)
        ));
        return this;
    }

    public BaiduHomePage goToHomePage() {
        driver.get("https://www.baidu.com/");
        wait.until(ExpectedConditions.visibilityOfElementLocated(SEARCH_INPUT));
        return new BaiduHomePage();
    }
}
