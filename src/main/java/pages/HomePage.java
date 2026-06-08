package pages;

import com.codeborne.selenide.Condition;

import java.time.Duration;

import static com.codeborne.selenide.Selectors.byXpath;
import static com.codeborne.selenide.Selenide.$;

public class HomePage {

    public void acesseOpenNewAccount() {
        $(byXpath("//*[@id=\"leftPanel\"]/ul/li[1]/a"))
                .click();
    }

    public void criarOpenNewAccount() {

        // esperar contas carregarem
        $("#fromAccountId option")
                .shouldBe(Condition.visible, Duration.ofSeconds(20));

        // selecionar conta origem
        $("#fromAccountId").selectOption(0);

        // selecionar tipo
        $("#type").selectOption("CHECKING");

        // clicar no botão
        $("input[value='Open New Account']")
                .shouldBe(Condition.visible)
                .click();
    }

    public void acessoNovaConta() {
        $("#openAccountResult h1")
                .shouldBe(Condition.visible, Duration.ofSeconds(30))
                .shouldHave(Condition.text("Account Opened!"));
    }

    public void acessarDetalheConta() {
        $("#newAccountId")
                .shouldBe(Condition.visible, Duration.ofSeconds(30))
                .click();
    }
}
