package core.setup;

import pages.*;

public class TestSetup {

    public LoginPage loginPage;
    public RegisterPage registerPage;
    public HomePage homePage;

    public TestSetup(){
        loginPage = new LoginPage();
        registerPage = new RegisterPage();
        homePage = new HomePage();
    }

}
