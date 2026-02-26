package ClientEntity;

public class ClientService {

    // não retorna nada por que tá fazendo a alteração do método já dentro do cliente que
    public static void adicionarSaldo(Client client, double valor){
        if(valor <= 0){
            throw new RuntimeException("Valor DEVE ser superior a '0.00' Reais");
        }
        client.setSaldo(client.getSaldo() + valor);
    }


    // os métodos são static para que eu não precise instanciar uma classe na Main
    public static void sacarDinheiro(Client client, double valor){
        if (valor > client.getSaldo()){
            throw new RuntimeException("Está tentando sacar mais do que possui");
        }
        client.setSaldo(client.getSaldo() - valor);
    }

    public static void tranferirSaldo(Client client1, Client client2, double valor){
        if(valor > client1.getSaldo()){
            throw new RuntimeException("Não possui saldo para realizar esta transação");
        }
        System.out.println(client1.getName() + " transferiu R$" + valor + " para " + client2.getName());
        client2.setSaldo(client2.getSaldo() + valor);
        client1.setSaldo(client1.getSaldo() - valor);
    }
}
