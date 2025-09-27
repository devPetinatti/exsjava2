import java.util.Scanner;

public class emprestimos {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o seu salário: ");
        double salario = scanner.nextDouble();

        System.out.print("Digite o número de pendências: ");
        int pendencia = scanner.nextInt();


        if (salario > 2500 && pendencia<=2) {
            System.out.print("Empréstimo aprovado!");
        } else {
            System.out.print("Empréstimo não aprovado!");        
        }

        scanner.close();

    }    
}
