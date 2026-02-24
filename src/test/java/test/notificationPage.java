package test;

import common.Utils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class notificationPage extends Utils {
    public static String url = "http://127.0.0.1:58080/index.html";

    public notificationPage() {
        super(url);
    }
    void notificationPage_Elemment() throws InterruptedException {//站内信元素
        //是否有标识符号
        driver.findElement(By.cssSelector("#index_div_message_list > div:nth-child(1) > div > div:nth-child(1) > span"));
        //是否显示回复标题
        driver.findElement(By.cssSelector("#index_div_message_list > div:nth-child(1) > div > div.col.text-truncate > a > span:nth-child(2)"));
        //是否显示回复内容
        driver.findElement(By.cssSelector("#index_div_message_list > div:nth-child(1) > div > div.col.text-truncate > div"));
    }
        /*
        * 检查是否回复成功
        * */
    void replyFil() throws InterruptedException {
        driver.findElement(By.cssSelector("body > div.page > header.navbar.navbar-expand-md.navbar-light.d-print-none > div > div > div:nth-child(2) > div > a > svg")).click();
        driver.findElement(By.cssSelector("#index_div_message_list > div:nth-child(1) > div > div.col.text-truncate > a > span:nth-child(2) > strong")).click();
       //driver.findElement(By.cssSelector("#index_div_message_list > div:nth-child(1) > div > div:nth-child(3) > a > svg"));
        //是否有标题
        driver.findElement(By.cssSelector("#index_message_detail_title"));
        //是否有内容
        driver.findElement(By.cssSelector("#index_message_detail_content"));
        //是否有取消按钮
        driver.findElement(By.cssSelector("#index_message_reply_cancel"));
        //点击回复按钮
       driver.findElement(By.cssSelector("#btn_index_message_reply")).click();
        driver.findElement(By.cssSelector("#index_message_reply_receive_user_name"));
        //等待输入框可见并激活，再输入内容
        WebElement inputBox = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("#index_message_reply_receive_content")
        ));
        //输入内容
        inputBox.click(); //激活输入框
        Thread.sleep(1000);
        inputBox.clear(); //清空原有内容
        inputBox.sendKeys("测试回复消息"); //输入内容
        //driver.findElement(By.cssSelector("#index_message_reply_receive_content")).sendKeys("测试回复消息");
        //点击发送按钮
        driver.findElement(By.cssSelector("#btn_index_send_message_reply")).click();
        String successMsg = driver.findElement(By.cssSelector("body > div.jq-toast-wrap.bottom-right > div")).getText();
        System.out.println(successMsg);
        driver.navigate().to("http://127.0.0.1:58080/index.html");
    }
    void replySuc() throws InterruptedException {
        driver.findElement(By.cssSelector("body > div.page > header.navbar.navbar-expand-md.navbar-light.d-print-none > div > div > div:nth-child(2) > div > a > svg")).click();
        driver.findElement(By.cssSelector("#index_div_message_list > div:nth-child(2) > div > div.col.text-truncate > a > span:nth-child(2) > strong")).click();

        //点击回复按钮
        driver.findElement(By.cssSelector("#btn_index_message_reply")).click();
        driver.findElement(By.cssSelector("#index_message_reply_receive_user_name"));
        //等待输入框可见并激活，再输入内容
        WebElement inputBox = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("#index_message_reply_receive_content")
        ));
        //输入内容
        inputBox.click(); //激活输入框
        Thread.sleep(1000);
        inputBox.clear(); //清空原有内容
        inputBox.sendKeys("测试回复消息"); //输入内容
        //点击发送按钮
        driver.findElement(By.cssSelector("#btn_index_send_message_reply")).click();
        String failMsg = driver.findElement(By.cssSelector("body > div.jq-toast-wrap.bottom-right > div")).getText();
        System.out.println(failMsg);
        driver.navigate().to("http://127.0.0.1:58080/index.html");
    }
}
