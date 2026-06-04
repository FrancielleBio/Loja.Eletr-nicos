import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Produto[] carrinho = new Produto[100];

        int quantidadeProdutos = 0;
        int opcao;

        System.out.println("=================================");
        System.out.println("BEM-VINDO À LOJA DE ELETRÔNICOS");
        System.out.println("=================================");

        do {

            System.out.println("\nEscolha um produto:");

            System.out.println("1 - Televisão - R$ 2500,00");
            System.out.println("2 - Rádio - R$ 200,00");
            System.out.println("3 - Videogame - R$ 3500,00");
            System.out.println("4 - Tablet - R$ 1800,00");
            System.out.println("5 - Celular - R$ 2200,00");
            System.out.println("0 - Finalizar compra");

            opcao = scanner.nextInt();

            switch (opcao) {

                case 1:
                    carrinho[quantidadeProdutos++] = new Televisao();
                    System.out.println("Televisão adicionada!");
                    break;

                case 2:
                    carrinho[quantidadeProdutos++] = new Radio();
                    System.out.println("Rádio adicionado!");
                    break;

                case 3:
                    carrinho[quantidadeProdutos++] = new Videogame();
                    System.out.println("Videogame adicionado!");
                    break;

                case 4:
                    carrinho[quantidadeProdutos++] = new Tablet();
                    System.out.println("Tablet adicionado!");
                    break;

                case 5:
                    carrinho[quantidadeProdutos++] = new Celular();
                    System.out.println("Celular adicionado!");
                    break;

                case 0:
                    System.out.println("\nFinalizando compra...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);

        double total = 0;

        int qtdTv = 0;
        int qtdRadio = 0;
        int qtdVideogame = 0;
        int qtdTablet = 0;
        int qtdCelular = 0;

        for (int i = 0; i < quantidadeProdutos; i++) {

            Produto produto = carrinho[i];

            total += produto.getPreco();

            if (produto instanceof Televisao) {
                qtdTv++;
            } else if (produto instanceof Radio) {
                qtdRadio++;
            } else if (produto instanceof Videogame) {
                qtdVideogame++;
            } else if (produto instanceof Tablet) {
                qtdTablet++;
            } else if (produto instanceof Celular) {
                qtdCelular++;
            }
        }

        System.out.println("\n===== RESUMO DA COMPRA =====");

        if (qtdTv > 0)
            System.out.println("Televisão: " + qtdTv);

        if (qtdRadio > 0)
            System.out.println("Rádio: " + qtdRadio);

        if (qtdVideogame > 0)
            System.out.println("Videogame: " + qtdVideogame);

        if (qtdTablet > 0)
            System.out.println("Tablet: " + qtdTablet);

        if (qtdCelular > 0)
            System.out.println("Celular: " + qtdCelular);

        System.out.printf("\nValor total: R$ %.2f%n", total);

        scanner.close();
    }
}