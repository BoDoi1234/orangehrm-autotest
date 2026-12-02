package demo.orangehrm.utils;

import demo.orangehrm.pages.BasePage;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jspecify.annotations.NonNull;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;

public class DriverUtils {
    private final Logger logger = LogManager.getLogger(DriverUtils.class);
    public static final String downloadDir = Path.of(System.getProperty("user.dir"), "download").toString();

    public WebDriver initBrowser() {
        logger.info("Start Initial Browser");
        String browserName = System.getProperty("browser", "chrome");

        WebDriver driver;
        switch (browserName) {
            case "chrome":
                ChromeOptions options = createOptions();
                driver = new ChromeDriver(options);
                break;

            case "firefox":
                driver = new FirefoxDriver();
                break;

            case "edge":
                driver = new EdgeDriver();
                break;

            default:
                    throw new RuntimeException(String.format("Unsupported browser: %s. Allow ['chrome', 'firefox', 'edge']", browserName));
        }

        if (!BasePage.headlessMode) {
            driver.manage().window().setSize(new Dimension(1920, 1080));
        }
        return driver;
    }

    private static @NonNull ChromeOptions createOptions() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--no-sandbox", "--window-size=1920,1080");
        if (BasePage.headlessMode) {
            options.addArguments("--headless=new");
        }

        Map<String, Object> prefs = new HashMap<>();
        prefs.put("download.default_directory", downloadDir);
        prefs.put("download.prompt_for_download", false);
        prefs.put("download.directory_upgrade", true);
        options.setExperimentalOption("prefs", prefs);
        return options;
    }

    public void quitBrowser(WebDriver driver) {
        if (driver != null) {
            logger.info("End Session: {}\n", driver.getWindowHandle());
            driver.quit();
        }
    }
}
