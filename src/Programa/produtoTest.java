package Programa;

import Dominio.Produto;

import java.util.Scanner;

public class produtoTest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Adicione um produto: ");
        String nome = sc.nextLine();

        System.out.println("Qual o preço deste produto: ");
        double preco = sc.nextDouble();
        sc.nextLine();

        Produto p1 = new Produto(nome, preco);

        System.out.println("Adicione um produto: ");
        String nome2 = sc.nextLine();

        System.out.println("Qual o preço deste produto: ");
        double preco2 = sc.nextDouble();
        sc.nextLine();

        Produto p2 = new Produto(nome2, preco2);

        System.out.println("Adicione um produto: ");
        String nome3 = sc.nextLine();

        System.out.println("Qual o preço deste produto: ");
        double preco3 = sc.nextDouble();
        sc.nextLine();

        Produto p3 = new Produto(nome3, preco3);

        p1.exibirtInfo();
        p2.exibirtInfo();
        p3.exibirtInfo();

    }
}
