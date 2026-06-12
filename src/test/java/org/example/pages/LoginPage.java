package org.example.pages;

import com.microsoft.playwright.Page;

public class LoginPage {

    private Page page;
    private String username = "input[name='username']";
    private String password = "input[name='password']";
    private String login = "button[type='submit']";


    public LoginPage(Page page)
    {
        this.page = page;
    }

    public void navigate()
    {
        page.navigate("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
    }
    public void login(String username, String password)
    {
        page.fill(this.username, username);
        page.fill(this.password,password);
        page.click(login);
    }
}
