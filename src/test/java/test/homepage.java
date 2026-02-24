package test;

import common.Utils;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class homepage extends Utils {
    public static String url = "http://127.0.0.1:58080/index.html";

    public homepage() {
        super(url);
    }
     void homepageElement() throws InterruptedException {//首页元素
        //板块信息(java板块)
         driver.findElement(By.cssSelector("#topBoardList > li.nav-item.active > a > span.nav-link-title"));
         //界面下方版权标识
         driver.findElement(By.cssSelector("#page-wrapper > footer > div > div > div > ul > li:nth-child(1)"));
        //检查搜索框
         driver.findElement(By.cssSelector("body > div.page > header.navbar.navbar-expand-md.navbar-light.d-print-none > div > div > div.nav-item.d-none.d-md-flex.me-3 > div > form > div > input"));
         //检查图标
         driver.findElement(By.cssSelector("body > div.page > header.navbar.navbar-expand-md.navbar-light.d-print-none > div > h1 > a > img"));
         //检查是否有首页文字
         driver.findElement(By.cssSelector("#article_list_board_title"));
         //检查白天模式黑体模式图标
         driver.findElement(By.cssSelector("body > div.page > header.navbar.navbar-expand-md.navbar-light.d-print-none > div > div > div:nth-child(2) > a.nav-link.px-0.hide-theme-dark > svg")).click();
         //sreenShot();
         driver.findElement(By.cssSelector("body > div.page > header.navbar.navbar-expand-md.navbar-light.d-print-none > div > div > div:nth-child(2) > a.nav-link.px-0.hide-theme-light > svg")).click();
         Thread.sleep(3000);

     }
     void jumpPostPage(){//跳转帖子页面
        //是否有发帖人头像
        driver.findElement(By.cssSelector("#artical-items-body > div:nth-child(1) > div > div.col-auto > span"));
         //是否有发帖人昵称
        driver.findElement(By.cssSelector("#artical-items-body > div:nth-child(1) > div > div.col > div.text-muted.mt-2 > div > div.col > ul > li:nth-child(1)"));
         //是否有发帖时间
        driver.findElement(By.cssSelector("#artical-items-body > div:nth-child(1) > div > div.col > div.text-muted.mt-2 > div > div.col > ul > li:nth-child(2)"));
         //是否有浏览量，点赞量，评论数
        driver.findElement(By.cssSelector("#artical-items-body > div:nth-child(1) > div > div.col > div.text-muted.mt-2 > div > div.col-auto.d-none.d-md-inline > ul > li:nth-child(1) > svg > path:nth-child(3)"));
        driver.findElement(By.cssSelector("#artical-items-body > div:nth-child(1) > div > div.col > div.text-muted.mt-2 > div > div.col-auto.d-none.d-md-inline > ul > li:nth-child(2) > svg"));
        driver.findElement(By.cssSelector("#artical-items-body > div:nth-child(1) > div > div.col > div.text-muted.mt-2 > div > div.col-auto.d-none.d-md-inline > ul > li:nth-child(3) > svg"));
         //点击文章标题是否可以跳转帖子详情页
        driver.findElement(By.cssSelector("#artical-items-body > div:nth-child(1) > div > div.col > div.text-truncate > a > strong")).click();
         String expectedUrl = "http://127.0.0.1:58080/index.html?theme=light";
         String currentUrl = driver.getCurrentUrl();

         if (currentUrl.equals(expectedUrl)) {
             System.out.println("点击文章标题可以跳转帖子详情页！");
         } else {
             System.out.println("点击文章标题跳转失败！");
             System.out.println("预期url：" + expectedUrl);
             System.out.println("实际url：" + currentUrl);
         }
         // 返回首页，继续后续测试
         driver.navigate().back();
     }
     void notificationPage() throws InterruptedException {//消息提醒页面
         WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        //点击消息提醒图标
        driver.findElement(By.cssSelector("body > div.page > header.navbar.navbar-expand-md.navbar-light.d-print-none > div > div > div:nth-child(2) > div > a > svg")).click();
        //是否有所有站内信标题
         String text1 = driver.findElement(By.cssSelector("#offcanvasEndLabel")).getAttribute("textContent");
         String text2 = driver.findElement(By.cssSelector("#index_div_message_list > div:nth-child(1) > div > div.col.text-truncate > a > span.index_message_item_statue")).getAttribute("textContent");
         String text3 = driver.findElement(By.cssSelector("#index_div_message_list > div:nth-child(2) > div > div.col.text-truncate > a > span.index_message_item_statue")).getAttribute("textContent");
         String text4 = driver.findElement(By.cssSelector("#index_div_message_list > div:nth-child(4) > div > div.col.text-truncate > a > span.index_message_item_statue")).getAttribute("textContent");
         System.out.println("标题：" + text1);
         System.out.println("回复状态1：" + text2);
         System.out.println("回复状态2：" + text3);
         System.out.println("回复状态3：" + text4);
         driver.navigate().to("http://127.0.0.1:58080/index.html");
         Thread.sleep(3000);
     }

}
