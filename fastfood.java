import java.util.Scanner;

public class fastfood {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("===== Menu de Lanches =====");
        System.out.println("1 - Hambúrguer     (R$ 12,00)");
        System.out.println("2 - Cachorro-quente (R$ 10,00)");
        System.out.println("3 - Batata Frita    (R$ 7,00)");
        System.out.print("Escolha uma opção (1 a 3): ");

        int opcao = scanner.nextInt();

        switch (opcao) {
            case 1:
                System.out.println("Você escolheu Hambúrguer - R$ 12,00");
                break;
            case 2:
                System.out.println("Você escolheu Cachorro-quente - R$ 10,00");
                break;
            case 3:
                System.out.println("Você escolheu Batata Frita - R$ 7,00");
                break;
            default:
                System.out.println("Opção inválida.");
        }

        scanner.close();
    }
}
