import BankEntity.Bank;
import ClientEntity.Client;
import ClientEntity.ClientService;
import ClientEntity.VipClient;

void main() {
    Client client01 = new Client();
    Bank bank = new Bank("Inter", 7584);
    Scanner sc = new Scanner(System.in);

    boolean cadastroBanco = true;
    while(cadastroBanco){

        System.out.println("Bem-vindo ao Banco " + bank.getName());
        System.out.println("Já é cliente nosso? S ou N");
        String respostaCadastro = sc.nextLine().toLowerCase();

        if(respostaCadastro.equals("s")){
            System.out.println("Certo. Enviarei você para outro protocolo");
            cadastroBanco = false;
        }
        else if(respostaCadastro.equals("n")){
            System.out.println("Ótimo, gostaria de se cadastrar? S ou N");
            respostaCadastro = sc.nextLine().toLowerCase();

            if (respostaCadastro.equals("s")){
                bank.addClient(client01);

                System.out.println("Digite seu nome: ");
                client01.setName(sc.nextLine());
                System.out.println("Seu nome é " + client01.getName());
                System.out.println("Agora, digite seu cpf");
                client01.setCpf(sc.nextLine());
                System.out.println(client01.getCpf());
                client01.setBankId(bank.getSerial());

                bank.listarClientes();

                System.out.println("Sua conta foi criada com sucesso, " + client01.getName());
                System.out.println("Seu saldo atual é R$" + client01.getSaldo());

                boolean userActionLoop = true;

                while (userActionLoop) {
                    System.out.println("O que gostaria de fazer?\nDepositar;\nSair\nSaldo\nInformações\nCrédito");
                    String userAction = sc.nextLine().toLowerCase();

                    if (userAction.equals("depositar")) {
                        System.out.println("Qual valor deseja depositar?");
                        double valorDeposito = sc.nextDouble();
                        ClientService.adicionarSaldo(client01, valorDeposito);

                        System.out.println("Foi depositado: " + valorDeposito);
                        System.out.println("Saldo atualizado para: " + client01.getSaldo());
                    }
                    else if (userAction.equals("saldo")) {
                        System.out.println("Saldo: R$" + client01.getSaldo());
                    }
                    else if (userAction.equals("info")){
                        client01.infoCliente(bank);
                    } else if (userAction.equals("credito")) {
                        System.out.println("Vamos checar sua disponibilidade para crédito");
                        bank.checarCredito(client01);
                        System.out.println("Limite de crédito é de: R$" + client01.getLimiteCredito());
                    } else if (userAction.equals("sair")) {
                        System.out.println("Ação Cancelada");
                        userActionLoop = false;
                        cadastroBanco = false;
                    }
                }
            }
            else if(respostaCadastro.equals("n")){
                System.out.println("Te estarei enviando para outro assistente. Obrigado");
                cadastroBanco = false;
            }
        }

    }



}