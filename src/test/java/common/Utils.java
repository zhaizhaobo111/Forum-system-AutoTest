package common;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;

public class Utils {
    public static WebDriver driver=null;
    public WebDriverWait wait=null;
        //创建驱动对象
    public static WebDriver createDriver() {
        //驱动对象已经创建好了/没有创建
        if (driver == null) {
            //下载驱动
            WebDriverManager.chromedriver().setup();
            //添加配置：允许访问所有的连接
            ChromeOptions options=new ChromeOptions();
            options.addArguments("--remote-allow-origins=*");
            //创建驱动对象
            driver=new ChromeDriver(options);
             //创建隐式等待
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
            driver.manage().window().maximize();
        }
        return driver;
    }

    public Utils(String url) {
        driver = createDriver();
        driver.get(url);
        wait=new WebDriverWait(driver,Duration.ofSeconds(5));
    }

    public void sreenShot(String str) throws IOException {
        //文件能不能按照天的维度按文件夹进行保存
        //文件格式 20230212-123030毫秒
        SimpleDateFormat sim1 = new SimpleDateFormat("yyyy-MM-dd");
        SimpleDateFormat sim2 = new SimpleDateFormat("HHmmssSS");
        String dirTime = sim1.format(System.currentTimeMillis());
        String fileTime= sim2.format(System.currentTimeMillis());
        // ./src/test/java/image/2026-02-04/test
        String filename ="./src/test/java/image/"+dirTime+"/"+str+"-"+fileTime+".png";
        File srcFile=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
        FileUtils.copyFile(srcFile,new File(filename));

    }

    public static void quit() {
        if (driver != null) {
            driver.quit();
        }
    }

}

