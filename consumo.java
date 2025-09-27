import java.util.Scanner;

public class consumo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite a distância percorrida (em KM): ");
        double km = scanner.nextDouble();

        System.out.print("Digite a quantidade de combustível consumido (em litros): ");
        double litro = scanner.nextDouble();

        double kmpl = km/litro;

        System.out.print("Consumo médio do veículo é de: " + kmpl + "Km/L");

        scanner.close();

    }    
}
