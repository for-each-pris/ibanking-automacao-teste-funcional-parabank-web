package pages;

import com.codeborne.selenide.Condition;

import java.time.Duration;

import static com.codeborne.selenide.Selectors.byId;
import static com.codeborne.selenide.Selectors.byXpath;
import static com.codeborne.selenide.Selenide.$;

public class LoginPage {


    public void digitarUsuario(String usuario) {
        $(byXpath("//*[@id=\"loginPanel\"]/form/div[1]/input")).shouldBe(Condition.visible, Duration.ofSeconds(30))
                .sendKeys(usuario);
    }

    public void digitarSenha(String senha) {
        $(byXpath("//*[@id=\"loginPanel\"]/form/div[2]/input")).shouldBe(Condition.visible, Duration.ofSeconds(30))
                .sendKeys(senha);
    }

    public void clicarBotao() {
        $(byXpath("//*[@id=\"loginPanel\"]/form/div[3]/input")).shouldBe(Condition.visible, Duration.ofSeconds(30))
                .click();
    }

}
