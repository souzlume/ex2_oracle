import java.util.Scanner;

public class DesafioFinanceiro {
    public static void main(String[] args) {
        String nome = "Lucas Melo de Souza";
        String tipoConta = "Corrente";
        double saldo = 1500;
        int opcao = 0   ;

        System.out.println("****************");
        System.out.println("\nNome do Cliente: " + nome);
        System.out.println("Tipo de Conta: " + tipoConta);
        System.out.println("Saldo Atual da Conta: " + saldo);
        System.out.println("\n****************");

        String menu = """
                ** Digite sua opção
                1 - Consultar valor
                2 - Transferir valor
                3 - Receber valor
                4 - Sair
                """;

        Scanner leitura = new Scanner(System.in);
        while (opcao != 4) {
            System.out.println(menu);
            opcao = leitura.nextInt();

            if  (opcao == 1) {
                System.out.println("O saldo atual é " + saldo);
            } else if (opcao == 2) {
                System.out.println("Quanto deseja transferir?");
                double valor = leitura.nextDouble();
                if (valor > saldo) {
                    System.out.println("Não há saldo para realizar transferência");
                } else {
                    saldo -= valor;
                    System.out.println("Saldo atualizado com sucesso! Veja como ficou: " + saldo);
                }
            } else if (opcao == 3) {
                System.out.println("Quanto deseja receber?");
                double valor = leitura.nextDouble();
                saldo += valor;
                System.out.println("Saldo atualizado com sucesso! Veja como ficou: " + saldo);
            } else if (opcao != 4) {
                System.out.println("Opção inválida");
            }
        }
    }
}
