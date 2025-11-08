package baseTest;

import com.shaft.driver.SHAFT;
import io.appium.java_client.remote.AutomationName;
import org.openqa.selenium.Platform;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {

    protected SHAFT.GUI.WebDriver driver;
    private SHAFT.TestData.JSON lambdaTestData;

    @BeforeMethod(alwaysRun = true)
    public void driverSetup(){
        lambdaTestData = new SHAFT.TestData.JSON("lambdaTestCredentials.json");
        String env = System.getProperty("ENV");
        switch (System.getProperty("destination")) {
            case "lambdaAndroid":
                SHAFT.Properties.platform.set().executionAddress("lambdatest");
                SHAFT.Properties.platform.set().targetPlatform(Platform.ANDROID.name());
                SHAFT.Properties.mobile.set().automationName(AutomationName.ANDROID_UIAUTOMATOR2);
                SHAFT.Properties.lambdaTest.set().username(lambdaTestData.getTestData(env + ".Android.username"));
                SHAFT.Properties.lambdaTest.set().accessKey(lambdaTestData.getTestData(env + ".Android.accessKey"));
                SHAFT.Properties.lambdaTest.set().appUrl(lambdaTestData.getTestData(env + ".Android.appUrl"));
                SHAFT.Properties.lambdaTest.set().deviceName(lambdaTestData.getTestData(env + ".Android.deviceName"));
                SHAFT.Properties.lambdaTest.set().platformVersion(lambdaTestData.getTestData(env + ".Android.platformVersion"));
                SHAFT.Properties.lambdaTest.set().isRealMobile(true);
                SHAFT.Properties.lambdaTest.set().visual(true);
                SHAFT.Properties.lambdaTest.set().geoLocation("US");
                SHAFT.Properties.lambdaTest.set().autoAcceptAlerts(true);
                driver = new SHAFT.GUI.WebDriver();
                break;
            case "lambdaIOS":
                SHAFT.Properties.platform.set().executionAddress("lambdatest");
                SHAFT.Properties.platform.set().targetPlatform(Platform.IOS.name());
                SHAFT.Properties.mobile.set().automationName(AutomationName.IOS_XCUI_TEST);
                SHAFT.Properties.lambdaTest.set().username(lambdaTestData.getTestData(env + ".IOS.username"));
                SHAFT.Properties.lambdaTest.set().accessKey(lambdaTestData.getTestData(env + ".IOS.accessKey"));
                SHAFT.Properties.lambdaTest.set().appUrl(lambdaTestData.getTestData(env + ".IOS.appUrl"));
                SHAFT.Properties.lambdaTest.set().deviceName(lambdaTestData.getTestData(env + ".IOS.deviceName"));
                SHAFT.Properties.lambdaTest.set().platformVersion(lambdaTestData.getTestData(env + ".IOS.platformVersion"));
                SHAFT.Properties.lambdaTest.set().isRealMobile(true);
                SHAFT.Properties.lambdaTest.set().visual(true);
                SHAFT.Properties.lambdaTest.set().geoLocation("US");
                SHAFT.Properties.lambdaTest.set().autoAcceptAlerts(true);
                driver = new SHAFT.GUI.WebDriver();
                break;
            case "localAndroid":
                SHAFT.Properties.platform.set().executionAddress("http://127.0.0.1:4723/");
                SHAFT.Properties.platform.set().targetPlatform(Platform.ANDROID.name());
                SHAFT.Properties.mobile.set().automationName(AutomationName.ANDROID_UIAUTOMATOR2);
                SHAFT.Properties.mobile.set().app(System.getProperty("user.dir") + lambdaTestData.getTestData(env + ".LocalAndroidBuild.location"));
                SHAFT.Properties.mobile.set().appActivity(lambdaTestData.getTestData(env + ".LocalAndroidBuild.appActivity"));
                SHAFT.Properties.mobile.set().appPackage(lambdaTestData.getTestData(env + ".LocalAndroidBuild.appPackage"));
                driver = new SHAFT.GUI.WebDriver();
                break;
            default:
                driver = null;
        }

    }

    @AfterMethod(alwaysRun = true)
    public void afterMethod(){
//        driver.quit();
    }

}
