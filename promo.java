import java.util.Scanner;

public class promo {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o valor do produto: ");
        double price = scanner.nextDouble();

        double promo = price * 0.10;

        double newPrice = price - promo;

        System.out.print("Valor com desconto: " + newPrice);

        scanner.close();
    }
}
  