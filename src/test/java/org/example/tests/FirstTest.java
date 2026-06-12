package org.example.tests;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import org.example.base.BaseTest;
import org.testng.annotations.Test;

import java.nio.file.Paths;

public class FirstTest extends BaseTest {

    @Test
    public void verifyTitle(){
        page.navigate("https://google.com/ncr");
        page.title();
    }
}
