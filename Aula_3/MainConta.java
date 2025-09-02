package Aula_3;

public class MainConta {
    public static void main(String[] args) {
        ContaBancaria c = new ContaBancaria();

        c.setId("Vinicius");
        c.setSaldo(6000);
        c.depositar(500);
        c.sacar(1000);

        c.imprimir();
    }
}
