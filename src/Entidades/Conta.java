package Entidades;

public class Conta {
    public String nome;
    private String cpf;
    private Double saldo;


    public Conta(){
        cpf = "0";
        saldo = 0.0;

    }
    public Conta(String nome, String cpf, Double saldo){
        this.nome = nome;
    }

    

    // MÉTODOS GET
    public Double getSaldo() {
        return saldo;
    }

    public String getCpf(){
        return cpf;
    }

    // MÉTODOS SET - Saldo ----------------------------------------------

    public void Depositar(Double valor){
        saldo = saldo + valor;
    }

    public void Sacar(Double valor){
        saldo = saldo - valor;
    }

    // MÉTODOS SET - Cpf --------------------------------------------------

    public void alterarCpf(String tempCpf){
        cpf = tempCpf;
    }


}
