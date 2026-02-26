package BankEntity;

import ClientEntity.Client;

import java.util.ArrayList;

public class Bank {

    private Integer serial;
    private String name;
    ArrayList<Client> clients = new ArrayList<>();

    public Bank(){}

    public Bank(String name, Integer serial) {
        this.name = name;
        this.serial = serial;
    }

    public Integer getSerial() {
        return serial;
    }

    public void setSerial(Integer serial) {
        this.serial = serial;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public ArrayList<Client> getClients() {
        return clients;
    }

    public void addClient(Client client){
        clients.add(client);
    }

    public void listarClientes(){
        for(Client c : clients){
            if(c.getName() == null){
                throw new RuntimeException("Nome do cliente não foi definido");
            }
            System.out.println(c.getName());
        }
    }

    public void checarCredito(Client client){
        if(client.getSaldo() >= 1500){
            System.out.println("Parabéns, você está apto para ter um cartão de crédito");
            client.setLimiteCredito(1500.00);
        }
    }
}
