package core.steps;

import core.setup.TestSetup;
import io.cucumber.java.pt.Dado;
import io.cucumber.java.pt.E;

import static com.codeborne.selenide.Selenide.open;

public class HomeSteps extends TestSetup {

    @Dado("que o usuário esteja na home do parabank")
    public void acesso_Open_New_Account() {
        homePage.acesseOpenNewAccount();
    }

    @E("clique em open new account")
    public void criar_Open_New_Account() {
        homePage.criarOpenNewAccount();
    }

    @E("exibe a mensagem da nova conta")
    public void number_Open_New_Account() {
        homePage.acessoNovaConta();
    }

    @E("acessar detalhes da conta")
    public void acessar_detalhe_conta() {
        homePage.acessarDetalheConta();
    }
}
