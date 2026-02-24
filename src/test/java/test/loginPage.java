package test;
import common.Utils;
import org.openqa.selenium.By;
import java.io.IOException;



public class loginPage extends Utils {
    public static String url="http://127.0.0.1:58080/sign-in.html";
    public loginPage() {
        super(url);
    }
    void loginPageLoadRight() throws IOException, IOException {
        //检查登陆页面的图片
        driver.findElement(By.cssSelector("body > div > div > div > div.col-lg.d-none.d-lg-block > img"));
        //检查输入框
        driver.findElement(By.cssSelector("#username"));
        driver.findElement(By.cssSelector("#password"));
        driver.findElement(By.cssSelector("#submit"));
        //sreenShot("方法名 "+Thread.currentThread().getStackTrace()[1].getMethodName());
    }
    /**
     * 检查正常登录情况
     */
    void loginSuc() throws InterruptedException, IOException {
            //输入账号username密码123456
        driver.findElement(By.cssSelector("#username")).clear();
        driver.findElement(By.cssSelector("#password")).clear();
        driver.findElement(By.cssSelector("#username")).sendKeys("username");
        driver.findElement(By.cssSelector("#password")).sendKeys("123456");
        driver.findElement(By.cssSelector("#submit")).click();
        //正常跳转（搜索框）
        driver.findElement(By.cssSelector("body > div.page > header.navbar.navbar-expand-md.navbar-light.d-print-none > div > div > div.nav-item.d-none.d-md-flex.me-3 > div > form > div > input"));
        Thread.sleep(3000);
    }
    void loginFail() throws IOException, InterruptedException {
        driver.findElement(By.cssSelector("#username")).clear();
        driver.findElement(By.cssSelector("#password")).clear();
        //用户或密码错误
        driver.findElement(By.cssSelector("#username")).sendKeys("username");
        driver.findElement(By.cssSelector("#password")).sendKeys("1111");
        driver.findElement(By.cssSelector("#submit")).click();
        //空密码或空用户名
        driver.findElement(By.cssSelector("#username")).sendKeys(" ");
        driver.findElement(By.cssSelector("#password")).sendKeys(" ");
        driver.findElement(By.cssSelector("#submit")).click();
        String failMsg=driver.findElement(By.cssSelector("body > div.jq-toast-wrap.bottom-right > div > h2")).getText();
        System.out.println(failMsg);
        Thread.sleep(3000);
    }

}
