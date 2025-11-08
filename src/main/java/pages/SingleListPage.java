package pages;

import com.shaft.driver.SHAFT;
import io.appium.java_client.AppiumBy;
import org.apache.commons.math3.analysis.function.Sin;
import org.openqa.selenium.By;

import java.util.Objects;

public class SingleListPage {

    private SHAFT.GUI.WebDriver driver;

    public SingleListPage(SHAFT.GUI.WebDriver driver){
        this.driver = driver;
        System.out.println(SHAFT.Properties.platform.targetPlatform());
        if (Objects.equals(SHAFT.Properties.platform.targetPlatform(), "ANDROID")){
            initiateAndroidIds();
        }else{
            initiateIOSidIds();
        }
    }

    //elements
    private By filterIcon;
    public static By filterItem(String FilterName){
        return By.xpath("//*[contains(@text, '" + FilterName + "')]");
    }
    private By filterBar;
    private By filterBarDismiss;
    private By bananasItem;
    private By orderButton;
    private By zipCodeField;
    private By shopAtAmazonButton;

    //actions
    public SingleListPage applyFilter(String filterName){
        driver.element().click(filterIcon);
        driver.element().click(filterItem(filterName));
        return this;
    }

    public SingleListPage dismissFilters(){
        driver.element().click(filterBarDismiss);
        return this;
    }

    public void purchaseItem(){
        driver.element().click(orderButton);
        driver.element().type(zipCodeField, "10001");
        driver.element().click(shopAtAmazonButton);
        String context = driver.browser().getContext();
        System.out.println(context);
    }
    //assertions
    public SingleListPage assertFilterAppliedCorrectly(){
        driver.element().assertThat(filterBar).exists();
        driver.element().assertThat(bananasItem).doesNotExist();
        return this;
    }





    private void initiateAndroidIds(){
        filterIcon = By.id("com.purplecover.anylist:id/show_filters_button");
        filterBar = By.id("com.purplecover.anylist:id/filter_bar_filter_name_label");
        filterBarDismiss = By.id("com.purplecover.anylist:id/filter_bar_dismiss_filter_button");
        bananasItem = AppiumBy.androidUIAutomator("new UiSelector().text(\"Bananas\")");
        orderButton = AppiumBy.androidUIAutomator("new UiSelector().text(\"Order Pickup or Delivery\")");
        shopAtAmazonButton = AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"com.purplecover.anylist:id/delete_row_background_binding\").instance(2)");
        zipCodeField = By.id("com.purplecover.anylist:id/edit_text_field");
    }

    private void initiateIOSidIds() {
    }
}
