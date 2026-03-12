package pages;

import com.codeborne.selenide.Condition;

import java.time.Duration;

import static com.codeborne.selenide.Selectors.byXpath;
import static com.codeborne.selenide.Selenide.$;

public class RegisterPage {

    public void acesseRegister() {
        $(byXpath("//*[@id=\"loginPanel\"]/p[2]/a"))
                .click();
    }

    public boolean usuarioJaExiste() {
        return $("#customer.username.errors").exists();
    }

    public void validarCadastroComSucesso() {
        $("#rightPanel p")
                .shouldHave(Condition.text("Your account was created successfully"));
    }

    public void digitarFirstName(String firstName) {
        $(byXpath("//*[@id='customer.firstName']"))
                .shouldBe(Condition.visible, Duration.ofSeconds(30))
                .sendKeys(firstName);
    }

    public void digitarLastName(String lastName) {
        $(byXpath("//*[@id='customer.lastName']"))
                .shouldBe(Condition.visible, Duration.ofSeconds(30))
                .sendKeys(lastName);
    }

    public void digitarAddress(String address) {
        $(byXpath("//*[@id='customer.address.street']"))
                .shouldBe(Condition.visible, Duration.ofSeconds(30))
                .sendKeys(address);
    }

    public void digitarCity(String city) {
        $(byXpath("//*[@id='customer.address.city']"))
                .shouldBe(Condition.visible, Duration.ofSeconds(30))
                .sendKeys(city);
    }

    public void digitarState(String state) {
        $(byXpath("//*[@id='customer.address.state']"))
                .shouldBe(Condition.visible, Duration.ofSeconds(30))
                .sendKeys(state);
    }

    public void digitarZipCode(String zipCode) {
        $(byXpath("//*[@id='customer.address.zipCode']"))
                .shouldBe(Condition.visible, Duration.ofSeconds(30))
                .sendKeys(zipCode);
    }

    public void digitarPhone(String phone) {
        $(byXpath("//*[@id='customer.phoneNumber']"))
                .shouldBe(Condition.visible, Duration.ofSeconds(30))
                .sendKeys(phone);
    }

    public void digitarSSN(String ssn) {
        $(byXpath("//*[@id='customer.ssn']"))
                .shouldBe(Condition.visible, Duration.ofSeconds(30))
                .sendKeys(ssn);
    }

    public void digitarUsername(String username) {
        $(byXpath("//*[@id='customer.username']"))
                .shouldBe(Condition.visible, Duration.ofSeconds(30))
                .sendKeys(username);
    }

    public void digitarPassword(String password) {
        $(byXpath("//*[@id='customer.password']"))
                .shouldBe(Condition.visible, Duration.ofSeconds(30))
                .sendKeys(password);
    }

    public void digitarConfirmPassword(String confirmPassword) {
        $(byXpath("//*[@id='repeatedPassword']"))
                .shouldBe(Condition.visible, Duration.ofSeconds(30))
                .sendKeys(confirmPassword);
    }

    public void clicarRegister() {
        $(byXpath("//input[@value='Register']"))
                .shouldBe(Condition.visible, Duration.ofSeconds(30))
                .click();
    }

}
