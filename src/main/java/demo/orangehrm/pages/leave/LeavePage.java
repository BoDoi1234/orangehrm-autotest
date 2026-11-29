package demo.orangehrm.pages.leave;

import demo.orangehrm.pages.layout.BaseLayoutPage;
import demo.orangehrm.pages.component.Calendar;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.pagefactory.ByChained;

public class LeavePage extends BaseLayoutPage {
    private final Logger logger = LogManager.getLogger(LeavePage.class);
    protected static final String LABEL_XPATH = "//form//label[text()='%s']/parent::*/following-sibling::*";
    protected static final String FORM_ACTIONS_XPATH = "//form//*[contains(@class, 'form-actions')]/button[text()=' %s ']";

    public LeavePage(WebDriver driver) {
        super(driver);
    }

    public ApplyLeavePage clickApplyButton() {
        topbarNavigationPanel.clickNavigationButton("Apply");
        logger.info("Click apply button\n");
        return new ApplyLeavePage(driver);
    }

    protected By getLocatorByLabel(String label) {
        return getDynamicXpath(LABEL_XPATH, label);
    }

    protected By getFormActionsByText(String text) {
        return getDynamicXpath(FORM_ACTIONS_XPATH, text);
    }
}
