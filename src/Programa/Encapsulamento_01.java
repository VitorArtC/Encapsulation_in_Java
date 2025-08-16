package Programa;

import Entidades.Conta;
import Entidades.Interface;

import java.util.Scanner;

public class Encapsulamento_01 {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        Interface ui = new Interface();

        ui.vertela();

        Conta c = new Conta();
        c.nome = "Vitor";

        double valor = teclado.nextDouble();
        c.Depositar(valor);
        System.out.println(c.getSaldo());

        valor = teclado.nextDouble();
        c.Sacar(valor);

        System.out.println(c.nome);
        System.out.println(c.getSaldo());
        System.out.println(c.getCpf());
    }
}
