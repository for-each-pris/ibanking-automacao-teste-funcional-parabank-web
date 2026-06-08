#language:pt

Funcionalidade: Registro de conta e acesso ao parabank

  Contexto:
    Cenario: Criação de usuário e login automático no sistema
    Dado que o usuário acesse a url "https://parabank.parasoft.com/parabank/index.htm"
    Quando acesse register
    E realize registro de conta
    Então o cadastro deve ser realizado com sucesso

    Cenario: Abertura de conta nova e acesso automático aos dados da conta
    Dado que o usuário esteja na home do parabank
    Quando clique em open new account
    E exibe a mensagem da nova conta
    Então acessar detalhes da conta

  #Cenário: Criação de nova conta com número da conta
    #Dado que o usuário esteja na home do Parabank
    #Quando solicitar a criação de uma nova conta informando o "numeroDaConta"
    #E a conta for criada com sucesso
    #Então os detalhes da nova conta devem ser exibidos para o "numeroDaConta"
