class ProgramaConta {
      public static void main(String []args) {

        Conta c1 = new Conta();

        c1.numero = 123;
        c1.titular = "Beatriz";
        c1.saldo = 1700;

        c1.depositar(500);
        c1.sacar(300);

        System.out.println("Titular" + c1.titular);
        System.out.println("Numero" + c1.numero);
        System.out.println("Saldo" + c1.saldo);
    }
}