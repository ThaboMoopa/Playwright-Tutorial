package org.example.pages;

import com.microsoft.playwright.Page;

public class HomePage {

    private Page page;
    private String timeLink = "getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName(\"Time\")";

    public HomePage(Page page)
    {
        this.page = page;
    }

    public void clickTimeLink()
    {
        page.click(timeLink);
    }
}
