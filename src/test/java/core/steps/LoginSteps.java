package core.steps;

import com.codeborne.selenide.Selenide;
import core.setup.TestSetup;
import io.cucumber.java.pt.Dado;
import io.cucumber.java.pt.E;

import static com.codeborne.selenide.Selenide.open;

public class LoginSteps extends TestSetup {

    @Dado("que o usuário acesse a url {string}")
    public void que_o_usuario_acesse_a_url(String url) {
        open(url);
    }
    @Dado("realize login")
    public void realize_login() {
        loginPage.digitarUsuario("parabank_user");
        loginPage.digitarSenha("secret_sauce");
        loginPage.clicarBotao();
    }

    @E("acesse register")
    public void acesse_register() {
        registerPage.acesseRegister();
    }

    @E("o cadastro deve ser realizado com sucesso")
    public void validarCadastro() {
        registerPage.validarCadastroComSucesso();
    }

    @Dado("realize registro de conta")
    public void registro_conta() {

        registerPage.digitarFirstName("Joao");
        registerPage.digitarLastName("Silva");
        registerPage.digitarAddress("Rua Teste 123");
        registerPage.digitarCity("São Paulo");
        registerPage.digitarState("SP");
        registerPage.digitarZipCode("01010000");
        registerPage.digitarPhone("11999999999");
        registerPage.digitarSSN("123456789");
        registerPage.digitarUsername(gerarLogin(8));
        registerPage.digitarPassword("123456");
        registerPage.digitarConfirmPassword("123456");

        registerPage.clicarRegister();

    }
    public static String gerarLogin(int tamanho) {

        String caracteres = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";

        // quantidade máxima possível
        if (tamanho > caracteres.length()) {
            throw new IllegalArgumentException("Tamanho maior que a quantidade de caracteres únicos disponíveis.");
        }

        StringBuilder login = new StringBuilder();

        while (login.length() < tamanho) {

            int indice = (int) (Math.random() * caracteres.length());
            char c = caracteres.charAt(indice);

            // adiciona somente se ainda não existir
            if (login.indexOf(String.valueOf(c)) == -1) {
                login.append(c);
            }
        }

        return login.toString();
    }
}