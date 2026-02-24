package test;

import common.Utils;
import org.openqa.selenium.By;

import java.io.IOException;

public class registerPage extends Utils {
    public static String url="http://127.0.0.1:58080/sign-up.html";
    public registerPage() {
        super(url);
    }
    void registerPageLoadRight() throws IOException, IOException {
        //检查图标
        driver.findElement(By.cssSelector("body > div > div > div.text-center.mb-4 > img"));
        driver.findElement(By.cssSelector("#signUpForm > div > h2"));
        //检查输入框
        driver.findElement(By.cssSelector("#username"));
        driver.findElement(By.cssSelector("#nickname"));
        driver.findElement(By.cssSelector("#password"));
        driver.findElement(By.cssSelector("#passwordRepeat"));
        driver.findElement(By.cssSelector("#policy"));
        driver.findElement(By.cssSelector("#submit"));
        //sreenShot("方法名 "+Thread.currentThread().getStackTrace()[1].getMethodName());
    }
    /**
     * 检查正常登录情况
     */
    void registerSuc() throws InterruptedException, IOException {
        //输入账号username密码123456
        driver.findElement(By.cssSelector("#username")).clear();
        driver.findElement(By.cssSelector("#nickname")).clear();
        driver.findElement(By.cssSelector("#password")).clear();
        driver.findElement(By.cssSelector("#passwordRepeat")).clear();
        driver.findElement(By.cssSelector("#username")).sendKeys("username02");
        driver.findElement(By.cssSelector("#nickname")).sendKeys("nickname02");
        driver.findElement(By.cssSelector("#password")).sendKeys("123456");
        driver.findElement(By.cssSelector("#passwordRepeat")).sendKeys("123456");
        driver.findElement(By.cssSelector("#policy")).click();
        driver.findElement(By.cssSelector("#submit")).click();


        String currentUrl = driver.getCurrentUrl();

        if (currentUrl.equals(url)) {
            System.out.println("注册成功，直接跳转到登录页！");

            // 验证用户名自动填充
            String expectedUsername = "username";
            String registerUsername = driver.findElement(By.cssSelector("#username")).getText();
            if (registerUsername.equals(expectedUsername)) {
                System.out.println("用户名可以自动填充！");
            } else {
                System.out.println("用户名不能自动填充！");
            }

            // 验证密码自动填充
            String expectedPassword = "12345";
            String registerPassword = driver.findElement(By.cssSelector("#password")).getText();
            if (registerPassword.equals(expectedPassword)) {
                System.out.println("密码可以自动填充！");
            } else {
                System.out.println("密码不能自动填充！");
            }
        } else {
            System.out.println("不能跳转到登录页！");
        }
        driver.findElement(By.cssSelector("body > div > div > div > div.col-lg.d-none.d-lg-block > img"));

        Thread.sleep(3000);
    }
    void registerFail() throws IOException, InterruptedException {
        driver.findElement(By.cssSelector("#username")).clear();
        driver.findElement(By.cssSelector("#nickname")).clear();
        driver.findElement(By.cssSelector("#password")).clear();
        driver.findElement(By.cssSelector("#passwordRepeat")).clear();
        //用户已存在
        driver.findElement(By.cssSelector("#username")).sendKeys("username");
        driver.findElement(By.cssSelector("#nickname")).sendKeys("nickname");
        driver.findElement(By.cssSelector("#password")).sendKeys("123456");
        driver.findElement(By.cssSelector("#passwordRepeat")).sendKeys("123456");
        driver.findElement(By.cssSelector("#policy")).click();
        driver.findElement(By.cssSelector("#submit")).click();
        //密码和确认密码不同
       /* driver.findElement(By.cssSelector("#username")).sendKeys("username");
        driver.findElement(By.cssSelector("#nickname")).sendKeys("nickname");
        driver.findElement(By.cssSelector("#password")).sendKeys("123456");
        driver.findElement(By.cssSelector("#passwordRepeat")).sendKeys("111456");
        driver.findElement(By.cssSelector("#policy")).click();
        driver.findElement(By.cssSelector("#submit")).click();*/
        Thread.sleep(3000);
    }

}

