import java.util.ArrayList;
import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Funcionario> funcionarios = new ArrayList<>();

        System.out.println("Cadastro de até 10 funcionários:");

        for (int i = 0; i < 10; i++) {
            System.out.println("\nFuncionário #" + (i + 1));
            System.out.print("Digite o tipo de funcionário (1 - Assalariado, 2 - Horista, 0 - Encerrar): ");
            int tipo = Integer.parseInt(sc.nextLine());

            if (tipo == 0) {
                break; // Encerra antes dos 10 se o usuário quiser
            }

            System.out.print("Nome: ");
            String nome = sc.nextLine();
            System.out.print("CPF: ");
            String cpf = sc.nextLine();
            System.out.print("Endereço: ");
            String endereco = sc.nextLine();
            System.out.print("Telefone: ");
            String telefone = sc.nextLine();
            System.out.print("Setor: ");
            String setor = sc.nextLine();

            if (tipo == 1) {
                System.out.print("Salário mensal: ");
                double salario = Double.parseDouble(sc.nextLine());
                funcionarios.add(new Assalariado(nome, cpf, endereco, telefone, setor, salario));
            } else if (tipo == 2) {
                System.out.print("Horas trabalhadas: ");
                double horas = Double.parseDouble(sc.nextLine());
                System.out.print("Valor da hora: ");
                double valorHora = Double.parseDouble(sc.nextLine());
                funcionarios.add(new Horista(nome, cpf, endereco, telefone, setor, horas, valorHora));
            } else {
                System.out.println("Tipo inválido. Tente novamente.");
                i--; // repete o índice
            }
        }

        System.out.println("\n--- FUNCIONÁRIOS E PAGAMENTOS ---");
        for (Funcionario f : funcionarios) {
            f.exibirDados();
            System.out.printf("Pagamento: R$ %.2f\n", f.calcularPagamento());
            System.out.println("-------------------------------");
        }

        System.out.print("\nInforme o percentual de aumento para todos os funcionários: ");
        double aumento = Double.parseDouble(sc.nextLine());

        for (Funcionario f : funcionarios) {
            f.aplicarAumento(aumento);
        }

        System.out.println("\n--- PAGAMENTOS APÓS AUMENTO ---");
        for (Funcionario f : funcionarios) {
            f.exibirDados();
            System.out.printf("Novo pagamento: R$ %.2f\n", f.calcularPagamento());
            System.out.println("-------------------------------");
        }

        sc.close();
    }
}
