# language: zh-CN
@ui @baidu
Feature: 百度搜索 UI 测试
  作为百度用户
  我希望能在首页完成搜索操作
  以便验证搜索功能在浏览器中正常工作

  Background:
    Given 打开百度首页

  @smoke @TC01
  Scenario: TC01 首页核心搜索元素可见
    Then 搜索框应可见
    And 「百度一下」按钮应可见

  @smoke @TC02
  Scenario: TC02 点击搜索按钮查询中文关键词
    When 在搜索框输入 "API测试"
    And 点击「百度一下」
    Then 搜索结果页应包含 "API测试"
    And 搜索结果区域应可见

  @TC03
  Scenario: TC03 搜索英文关键词
    When 搜索关键词 "Selenium"
    Then 搜索结果页应包含 "Selenium"
    And 搜索结果区域应可见

  @TC04
  Scenario: TC04 使用 Enter 键触发搜索
    When 在搜索框按 Enter 键搜索 "Java"
    Then 搜索结果页应包含 "Java"
    And 结果页搜索框应可见

  @TC05
  Scenario: TC05 首页标题包含百度标识
    Then 页面标题应包含 "百度"

  @TC06
  Scenario: TC06 搜索多词关键词
    When 搜索关键词 "Java 自动化测试"
    Then 搜索结果页应包含 "Java"
    And 搜索结果区域应可见

  @TC07
  Scenario: TC07 结果页保留搜索关键词
    When 搜索关键词 "TestNG"
    Then 结果页搜索框内容应包含 "TestNG"

  @TC08
  Scenario: TC08 在结果页重新搜索新关键词
    When 搜索关键词 "Cucumber"
    And 在结果页搜索 "Maven"
    Then 搜索结果页应包含 "Maven"

  @TC09
  Scenario: TC09 从结果页返回首页
    When 搜索关键词 "百度"
    And 从结果页返回百度首页
    Then 当前应在百度首页

  @TC10
  Scenario: TC10 清空搜索框后重新输入并搜索
    When 在搜索框输入 "临时关键词"
    And 清空搜索框
    And 在搜索框输入 "JUnit"
    And 点击「百度一下」
    Then 搜索结果页应包含 "JUnit"
