package test;

import common.Utils;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.IOException;
import java.security.Key;
import java.time.Duration;
import java.util.concurrent.TimeUnit;

public class my_postPage extends Utils {
    public static String url = "http://127.0.0.1:58080/index.html";

    public my_postPage() {
        super(url);
    }

    void my_postPageElement() {
        //点击我的头像
        driver.findElement(By.cssSelector("body > div.page > header.navbar.navbar-expand-md.navbar-light.d-print-none > div > div > div.nav-item.dropdown > a")).click();
        //点击我的帖子进入我的帖子页面
        driver.findElement(By.cssSelector("#index_user_profile")).click();
        //是否有头像
        //driver.findElement(By.cssSelector("#profile_avatar"));
        //是否有昵称
        driver.findElement(By.cssSelector("#profile_nickname"));
        //是否发帖数
        driver.findElement(By.cssSelector("#bit-forum-content > div.page-header.d-print-none > div > div > div.col > div > div:nth-child(1)"));
        //是否有邮箱
        driver.findElement(By.cssSelector("#bit-forum-content > div.page-header.d-print-none > div > div > div.col > div > div:nth-child(2)"));
        //是否有注册日期
        driver.findElement(By.cssSelector("#bit-forum-content > div.page-header.d-print-none > div > div > div.col > div > div:nth-child(3)"));
        //是否有个人介绍
        driver.findElement(By.cssSelector("#bit-forum-content > div.page-body > div > div > div.col-lg-4 > div > div > div > div > h2"));
        //是否有文章内容
        driver.findElement(By.cssSelector("#profile_article_body > li:nth-child(1) > div.card.timeline-event-card > div > div > div > div > div.text-truncate > a > strong"));
        //是否有点赞数，浏览数，评论数
        driver.findElement(By.cssSelector("#profile_article_body > li:nth-child(1) > div.card.timeline-event-card > div > div > div > div > div.text-muted.mt-2 > div > div.col > ul > li"));
        driver.findElement(By.cssSelector("#profile_article_body > li:nth-child(1) > div.card.timeline-event-card > div > div > div > div > div.text-muted.mt-2 > div > div.col-auto.d-none.d-md-inline > ul > li:nth-child(1) > svg"));
        driver.findElement(By.cssSelector("#profile_article_body > li:nth-child(1) > div.card.timeline-event-card > div > div > div > div > div.text-muted.mt-2 > div > div.col-auto.d-none.d-md-inline > ul > li:nth-child(2) > svg"));
        driver.findElement(By.cssSelector("#profile_article_body > li:nth-child(1) > div.card.timeline-event-card > div > div > div > div > div.text-muted.mt-2 > div > div.col-auto.d-none.d-md-inline > ul > li:nth-child(3) > svg"));
        //点击发私信按钮
        driver.findElement(By.cssSelector("#btn_profile_send_message")).click();
        //是否有标题（发布站内信）
        driver.findElement(By.cssSelector("#index_message_modal > div > div > div.modal-header > h5"));
        driver.findElement(By.cssSelector("#index_message_receive_content")).sendKeys("测试输入我的帖子");
        //点击发布按钮
        driver.findElement(By.cssSelector("#btn_index_send_message")).click();
        String sucMsg = driver.findElement(By.cssSelector("body > div.jq-toast-wrap.bottom-right > div")).getText();
        System.out.println(sucMsg);
        driver.navigate().to("http://127.0.0.1:58080/index.html");
    }

    void jumpOtherPost() {
        driver.findElement(By.cssSelector("body > div.page > header.navbar.navbar-expand-md.navbar-light.d-print-none > div > div > div.nav-item.dropdown > a")).click();
        //点击我的帖子进入我的帖子页面
        driver.findElement(By.cssSelector("#index_user_profile")).click();
        driver.findElement(By.cssSelector("#profile_article_body > li:nth-child(1) > div.card.timeline-event-card > div > div > div > div > div.text-truncate > a > strong")).click();
        //是否有标题
        driver.findElement(By.cssSelector("#details_article_title"));
        //是否有发布时间
        driver.findElement(By.cssSelector("#details_article_createTime"));
        //是否有头像
        driver.findElement(By.cssSelector("#article_details_author_avatar"));
        //是否有昵称
        driver.findElement(By.cssSelector("#article_details_author_name"));
        //是否有发私信按钮
        driver.findElement(By.cssSelector("#div_details_send_message"));
        //是否有点赞按钮
        driver.findElement(By.cssSelector("#details_btn_like_count"));
        //是否有编辑按钮
        driver.findElement(By.cssSelector("#details_artile_edit > span"));
        //是否有删除帖子按钮
        driver.findElement(By.cssSelector("#bit-forum-content > div.page-body > div > div > div:nth-child(1) > div.col-9.card.card-lg > div.card-footer.bg-transparent.mt-auto.justify-content-end > div > div:nth-child(3) > div > a > span"));
        driver.navigate().to("http://127.0.0.1:58080/index.html");
    }
    void publicNewPost() throws InterruptedException, IOException {
        //点击发布新帖子
        driver.findElement(By.cssSelector("#bit-forum-content > div.page-header.d-print-none > div > div > div.col-auto.ms-auto.d-print-none > div > a.btn.btn-primary.d-none.d-sm-inline-block.article_post")).click();
        //是否有标题发新帖
        driver.findElement(By.cssSelector("#bit-forum-content > div.page-header.d-print-none > div > div > div > h2"));
        //是否有板块选择
        driver.findElement(By.cssSelector("#article_post_borad"));
        //异常测试，无标题
        driver.findElement(By.cssSelector("#article_post_title")).clear();
        TimeUnit.SECONDS.sleep(5);
        //点击按钮
            // 等待元素存在
            WebElement submitBtn = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("article_post_submit")));
            // 滚动到元素位置
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", submitBtn);
            // 短暂等待滚动完成
            Thread.sleep(500);
            // 尝试常规点击
            submitBtn.click();
        String failPost1=driver.findElement(By.cssSelector("body > div.jq-toast-wrap.bottom-right > div")).getText();
        System.out.println(failPost1);
        //异常测试 有标题无内容
        driver.findElement(By.cssSelector("#article_post_title")).sendKeys("帖子标题测试");
        TimeUnit.SECONDS.sleep(3);
        driver.findElement(By.cssSelector("#article_post_submit")).click();
            // 滚动到元素位置
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", submitBtn);

            // 短暂等待滚动完成
            Thread.sleep(500);

            // 尝试常规点击
            submitBtn.click();

        String failPost2=driver.findElement(By.cssSelector("body > div.jq-toast-wrap.bottom-right > div")).getText();
        System.out.println(failPost2);
        //测试正常发布
        driver.findElement(By.cssSelector("#article_post_title")).clear();
        driver.findElement(By.cssSelector("#article_post_title")).sendKeys("帖子标题测试");
        //driver.findElement(By.cssSelector("#article_post_title")).sendKeys(Keys,TAB);
        WebElement contentInput=driver.switchTo().activeElement();
        contentInput.sendKeys("11111");
        TimeUnit.SECONDS.sleep(5);

        driver.findElement(By.cssSelector("#article_post_submit")).click();
            // 滚动到元素位置
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", submitBtn);
            // 短暂等待滚动完成
            Thread.sleep(500);
            // 尝试常规点击
            submitBtn.click();

        String sucPost=driver.findElement(By.cssSelector("body > div.jq-toast-wrap.bottom-right > div")).getText();
        System.out.println(sucPost);
        //sreenShot("方法名 "+Thread.currentThread().getStackTrace()[1].getMethodName());
        driver.navigate().to("http://127.0.0.1:58080/index.html");
    }
}
