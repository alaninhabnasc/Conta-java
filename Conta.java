class Conta {
    int numero = 0;
    String titular = "";
    double saldo = 0.0;

    public Conta() {
    }
    

    public void depositar(double valor){
      saldo += valor;
      
      System.out.println("Depósito concluído");
    }
    public void sacar(double valor) {
        if (valor <= this.saldo) {
            this.saldo -= valor;
            System.out.println("saque com sucesso");
        } else {
            System.out.println("saque não efetuado");
        
        }
    }
}
