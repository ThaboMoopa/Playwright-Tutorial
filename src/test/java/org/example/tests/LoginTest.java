package org.example.tests;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.*;
import org.example.base.BaseTest;
import org.example.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.*;
public class LoginTest extends BaseTest {

    private LoginPage login;

        @Test
        public void test() {
            tests.info("Navigating to login page");
            login = new LoginPage(page);
            login.navigate();
            tests.info("Adding username and Password, then click continue");
            login.login("Admin", "admin123");
//            page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Time")).click();
     }
}
