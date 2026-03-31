//Nome: Miguel José
// Ra: 1261944632

import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        double saldo = 1000, d , s ;
        int opcao = 10;

        System.out.print("Bem vindo ao banco digital Morro");
        

        while (opcao != 0) {
            System.out.print("\n Digite \n 1 para depositar\n 2 para sacar\n 3 para consultar saldo \n 0 para sair: ");
            opcao = scanner.nextInt();
            switch (opcao) {
                case 1:
                    System.out.print("Digite o valor que você quer depositar: ");
                    d = scanner.nextDouble();
                    while (d <= 0) {
                        System.out.print("Valor invalido coloque outro: ");
                        d = scanner.nextDouble();
                    }
                    saldo += d;                   
                    break;
                case 2:
                    System.out.print("Digite o valor que você quer Sacar: ");
                    s = scanner.nextDouble();
                    while (s <= 0 || s > saldo) {
                        System.out.print("Valor invalido coloque outro: ");
                        s = scanner.nextDouble();
                    }
                    saldo -= s;
                    break;
                case 3:
                    String saldoFormatado = String.format("R$ %.2f", saldo);
                    System.out.print("\n O seu saldo é " + saldoFormatado);
                    break;
            
                default:
                     System.out.print("Programa encerrado");
                    break;
            }
       
            
        }



    }
}
