package Aula_3;

public class ContaBancaria {
    
    private String id;
    private double saldo;

    public String getId(){
        return id;
    }

    public void setId(String id){
        this.id = id;
    }

    public double getSaldo(){
        return saldo;
    }

    public void setSaldo(double saldo){
        System.out.println("Saldo: " + saldo);
        this.saldo = saldo;
    }

    public void depositar(double valor){
        saldo = saldo + valor;
        System.out.println("depositar: " + valor);
    }

    public void sacar(double valor){
        if (saldo > valor) {
            saldo = saldo - valor;
            System.out.println("Sacar: " + valor);
        }else{
            System.out.println("Nao eh possivel sacar valor maior que a conta");
        }
        
    }

    public void imprimir(){
        System.out.println("Saldo final: " + saldo);
    }
}
