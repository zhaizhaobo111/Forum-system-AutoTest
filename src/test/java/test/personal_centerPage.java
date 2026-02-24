package test;

import common.Utils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class personal_centerPage extends Utils {
    public static String url = "http://127.0.0.1:58080/index.html";

    public personal_centerPage() {
        super(url);
    }

    void jumpPersonal_centerPage() throws InterruptedException {
        //点击我的头像
        driver.findElement(By.cssSelector("#index_nav_avatar")).click();
        //点击个人中心
        driver.findElement(By.cssSelector("#index_user_settings")).click();
        //是否有用户中心标题
        driver.findElement(By.cssSelector("#bit-forum-content > div.page-header.d-print-none > div > div > div > h2"));
        //是否有头像
        driver.findElement(By.cssSelector("#settings_avatar"));
        //是否可以修改昵称
        Thread.sleep(1000);
        //是否有昵称
        driver.findElement(By.cssSelector("#bit-forum-content > div.page-body > div > div > div > div.col.d-flex.flex-column > div > h3:nth-child(4)"));
        driver.findElement(By.cssSelector("#setting_input_nickname")).clear();
        driver.findElement(By.cssSelector("#setting_input_nickname")).sendKeys("nickname123");
        //是否可以修改邮箱地址
        driver.findElement(By.cssSelector("#setting_input_email")).clear();
        driver.findElement(By.cssSelector("#setting_input_email")).sendKeys("3211@qq.com");
        //是否修改电话号码
        driver.findElement(By.cssSelector("#setting_input_phoneNum")).clear();
        driver.findElement(By.cssSelector("#setting_input_phoneNum")).sendKeys("1433223");
        Thread.sleep(1000);
        //是否可以修改个人简介
        driver.findElement(By.cssSelector("#settings_textarea_remark")).clear();
        driver.findElement(By.cssSelector("#settings_textarea_remark")).sendKeys("测试测试11");
        Thread.sleep(1000);
        //是否可以修改密码
        driver.findElement(By.cssSelector("#settings_input_oldPassword")).sendKeys("123123");
        // 输入新密码
        driver.findElement(By.cssSelector("#settings_input_newPassword")).sendKeys("123123");
        // 输入确认密码
        driver.findElement(By.cssSelector("#settings_input_passwordRepeat")).sendKeys("123123");
        driver.findElement(By.cssSelector("#settings_submit_password")).click();
        driver.navigate().to("http://127.0.0.1:58080/index.html");
    }
}

