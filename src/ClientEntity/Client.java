package ClientEntity;

import BankEntity.Bank;

public class Client {

    private Long id;
    private String name;
    private String cpf;
    private Integer bankId;
    private Double saldo;
    private Double limiteCredito;

    public Client(){}

    public Client(String name, Double saldo, Integer bankId, String cpf) {
        this.name = name;
        this.saldo = saldo;
        this.bankId = bankId;
        this.cpf = cpf;
    }

    public Double getSaldo() {
        if(saldo == null){
            return 0.00;
        }
        return saldo;
    }

    public void setSaldo(Double saldo) {
        this.saldo = saldo;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        int cpfLen = cpf.length();
        if(cpfLen != 11){
            throw new RuntimeException("Cpf precisa ter necessariamente 11 digitos.");
        }
        this.cpf = cpf;
    }

    public Integer getBankId() {
        return bankId;
    }

    public void setBankId(Integer bankId) {
        this.bankId = bankId;
    }

    public Double getLimiteCredito() {
        return limiteCredito;
    }

    public void setLimiteCredito(Double limiteCredito) {
        if(limiteCredito >= 5000){
            throw new RuntimeException("Clientes padrões podem ter no máximo R$4999,00 de crédito");
        } else if (limiteCredito < 100) {
            throw new RuntimeException("Crédito mínimo é de R$100,00");
        }
        this.limiteCredito = limiteCredito;
    }

    public void infoCliente(Bank bank){
        System.out.println("Nome do cliente: " + getName());
        System.out.println("Saldo na conta: " + getSaldo());
        System.out.println("CPF do cliente: " + getCpf());
        System.out.println("Cadastrado no banco: " + bank.getSerial());
    }
}
