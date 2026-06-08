package com.automation.steps;

import com.automation.pages.BaiduHomePage;
import com.automation.pages.BaiduSearchResultsPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class BaiduSearchSteps {

    private BaiduHomePage homePage;
    private BaiduSearchResultsPage resultsPage;

    @Given("打开百度首页")
    public void openBaiduHomePage() {
        homePage = new BaiduHomePage().open();
    }

    @When("在搜索框输入 {string}")
    public void typeKeyword(String keyword) {
        homePage.typeKeyword(keyword);
    }

    @When("点击「百度一下」")
    public void clickSearchButton() {
        resultsPage = homePage.clickSearch();
    }

    @When("在搜索框按 Enter 键搜索 {string}")
    public void searchByEnter(String keyword) {
        resultsPage = homePage.searchByEnter(keyword);
    }

    @When("清空搜索框")
    public void clearSearchBox() {
        homePage.clearSearchBox();
    }

    @When("在结果页搜索 {string}")
    public void searchAgain(String keyword) {
        resultsPage = resultsPage.searchAgain(keyword);
    }

    @When("从结果页返回百度首页")
    public void goBackToHomePage() {
        homePage = resultsPage.goToHomePage();
    }

    @When("搜索关键词 {string}")
    public void searchKeyword(String keyword) {
        resultsPage = homePage.search(keyword);
    }

    @Then("搜索框应可见")
    public void searchBoxShouldBeVisible() {
        Assert.assertTrue(homePage.isSearchBoxVisible(), "搜索框不可见");
    }

    @Then("「百度一下」按钮应可见")
    public void searchButtonShouldBeVisible() {
        Assert.assertTrue(homePage.isSearchButtonVisible(), "「百度一下」按钮不可见");
    }

    @Then("页面标题应包含 {string}")
    public void pageTitleShouldContain(String text) {
        Assert.assertTrue(homePage.pageTitleContains(text), "页面标题未包含: " + text);
    }

    @Then("搜索框内容应为 {string}")
    public void searchBoxValueShouldBe(String expected) {
        String actual = homePage.getSearchBoxValue();
        Assert.assertEquals(actual, expected, "搜索框内容不匹配");
    }

    @Then("搜索结果页应包含 {string}")
    public void resultsShouldContainKeyword(String keyword) {
        Assert.assertTrue(resultsPage.bodyContainsKeyword(keyword), "搜索结果未包含关键词: " + keyword);
    }

    @Then("搜索结果区域应可见")
    public void resultsContainerShouldBeVisible() {
        Assert.assertTrue(resultsPage.hasResultsContainer(), "未找到搜索结果区域");
    }

    @Then("结果页搜索框应可见")
    public void resultsPageSearchBoxShouldBeVisible() {
        Assert.assertTrue(resultsPage.searchBoxIsVisible(), "结果页搜索框不可见");
    }

    @Then("结果页搜索框内容应包含 {string}")
    public void resultsPageSearchBoxShouldContain(String keyword) {
        Assert.assertTrue(resultsPage.getSearchBoxValue().contains(keyword), "结果页搜索框未保留关键词");
    }

    @Then("当前应在百度首页")
    public void shouldBeOnHomePage() {
        Assert.assertTrue(homePage.isSearchBoxVisible(), "未回到百度首页");
        Assert.assertTrue(homePage.isSearchButtonVisible(), "首页搜索按钮不可见");
    }
}
