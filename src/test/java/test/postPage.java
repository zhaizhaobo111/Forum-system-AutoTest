package test;

import common.Utils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class postPage extends Utils {
    public static String url = "http://127.0.0.1:58080/index.html";

    public postPage() {
        super(url);
    }
    void replyToPost() throws InterruptedException {
        //点击文章标题
        driver.findElement(By.cssSelector("#artical-items-body > div:nth-child(1) > div > div.col > div.text-truncate > a > strong")).click();
        //标题
        driver.findElement(By.cssSelector("#details_article_title"));
        //头像
        driver.findElement(By.cssSelector("#article_details_author_avatar"));
        //昵称
        driver.findElement(By.cssSelector("#article_details_author_name"));
        //点赞功能
        driver.findElement(By.cssSelector("#details_btn_like_count")).click();
        //发私信功能
        driver.findElement(By.cssSelector("#btn_details_send_message > svg")).click();
        driver.findElement(By.cssSelector("#index_message_receive_content")).sendKeys("测试发私信功能！");
        driver.findElement(By.cssSelector("#btn_index_send_message > svg")).click();
        // 打印发送成功提示
        String sucMsg = driver.findElement(By.cssSelector("body > div.jq-toast-wrap.bottom-right > div > h2")).getText();
        System.out.println(sucMsg);
        Thread.sleep(1000);
        driver.navigate().to("http://127.0.0.1:58080/index.html");
        // 测试空评论提示
       /* driver.findElement(By.cssSelector("#details_btn_article_reply > svg")).click();
        String emptyCommentTip = driver.findElement(By.cssSelector("body > div.jq-toast-wrap.bottom-right > div:nth-child(1)")).getText();
        System.out.println(emptyCommentTip);*/
    }
   void postEdit() throws InterruptedException {
        // 点击自己帖子标题
        driver.findElement(By.xpath("//*[@id=\"artical-items-body\"]/div[7]/div/div[2]/div[1]/a/strong")).click();
        // 测试点赞按钮
        driver.findElement(By.cssSelector("#details_btn_like_count")).click();

        // 测试编辑按钮，验证跳转到编辑页
        driver.findElement(By.cssSelector("#details_artile_edit > span")).click();
        //是否有编辑标题
        driver.findElement(By.cssSelector("#bit-forum-content > div.page-header.d-print-none > div > div > div > h2"));
        //是否有编辑标题板块标题
        driver.findElement(By.cssSelector("#bit-forum-content > div.page-body > div > div > div > div > div.card-body > div.row.align-items-center > div.col-2 > h2"));
        //是否有编辑标题java分类
        driver.findElement(By.cssSelector("#edit_article_board_name"));
        //点击提交按钮
       // 等待编辑页面加载完成
       WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
       wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("#edit_article_content_area")));
       // 4. 操作 CodeMirror 编辑器（
       // 方式：通过 JavaScript 直接操作 CodeMirror 实例，而非 DOM 元素
       String newContent = "1111111";
       JavascriptExecutor js = (JavascriptExecutor) driver;
       // 清空编辑器内容
       js.executeScript("document.querySelector('.CodeMirror').CodeMirror.setValue('');");
       // 设置新内容
       js.executeScript("document.querySelector('.CodeMirror').CodeMirror.setValue(arguments[0]);", newContent);
       // 等待元素存在
       WebElement submitBtn = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("edit_article_submit")));
       // 滚动到元素位置
       ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", submitBtn);
       // 短暂等待滚动完成
       Thread.sleep(500);
       // 尝试常规点击
       submitBtn.click();
        String sucMsg=driver.findElement(By.cssSelector("body > div.jq-toast-wrap.bottom-right > div")).getText();
       System.out.println(sucMsg);
        //driver.findElement(By.cssSelector("#edit_article_submit")).click();
    }
    void postDelete(){
        // 点击自己帖子标题
        /*driver.findElement(By.cssSelector("#artical-items-body > div:nth-child(7) > div > div.col > div.text-truncate > a > strong")).click();
        // 点击删除按钮
        driver.findElement(By.cssSelector("#bit-forum-content > div.page-body > div > div > div:nth-child(1) > div.col-9.card.card-lg > div.card-footer.bg-transparent.mt-auto.justify-content-end > div > div:nth-child(3) > div > a > span")).click();
        // 验证删除确认弹窗存在
        driver.findElement(By.cssSelector("#details_delete_modal > div > div > div.modal-body.text-center.py-4 > svg"));*/
    }
}
