package ClientEntity;

public class VipClient extends Client {

    public Double limiteCredito;

    public VipClient(){}

    public VipClient(String name, Double saldo, Integer bankId, String cpf, Double limiteCredito) {
        super(name, saldo, bankId, cpf);
        this.limiteCredito = limiteCredito;
    }

    @Override
    public Double getLimiteCredito() {
        return limiteCredito;
    }

    @Override
    public void setLimiteCredito(Double limiteCredito) {
        this.limiteCredito = limiteCredito;
    }
}
