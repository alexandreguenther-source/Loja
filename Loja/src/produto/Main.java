package produto;

import java.util.Scanner;



public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println();

        System.out.println("============PROGRMA DE VENDAS DE UMA LOJA=========");
        System.out.println();

        System.out.println("Entre com o nome do produto.");
        String nome = sc.nextLine();
        System.out.println("Entre com o preço do produto.");
        double preco = sc.nextDouble();
        System.out.println("Entre com a quantidade do produto.");
        int quantidade = sc .nextInt();
        System.out.println();

        Produto p1 = new Produto(nome, preco,quantidade);
        System.out.println("==========PRODUTOS ATUALIZADOS========");
        System.out.println();

        System.out.println(p1.toString());
        System.out.println();

        System.out.println("Entre com uma quantidade para adicionar ao estoque. ");
        quantidade = sc.nextInt();
        p1.addProduto(quantidade);
        System.out.println();

        System.out.println("==========PRODUTOS ATUALIZADOS=======");
        System.out.println();
        System.out.println(p1.toString());
        System.out.println();

        System.out.println("Entre com uma quantidade para baixar o estoque.");
        quantidade = sc.nextInt();
        p1.removerProduto(quantidade);
        System.out.println();

        System.out.println("==========PRODUTOS ATUALIZADOS=======");
        System.out.println();
        System.out.println(p1.toString());
       

    }
    
}
