package br.com.empresa.model;

import br.com.empresa.dao.FuncionarioDAO;
import java.util.Scanner;

public class Principal {
    private static Scanner sc = new Scanner(System.in);
    private static FuncionarioDAO dao = new FuncionarioDAO();
    private static int nivelAcesso = 0;

    private static class VoltarMenuException extends RuntimeException {}

    public static void main(String[] args) {
        if (!realizarLogin()) {
            System.out.println("Sistema encerrado.");
            return;
        }

        int opcao = -1;
        while (opcao != 0) {
            try {
                exibirMenuPorNivel();
                System.out.print("Opção: ");
                opcao = Integer.parseInt(sc.nextLine());

                if (temPermissao(opcao)) {
                    switch (opcao) {
                        case 1 -> cadastrar();
                        case 2 -> listar();
                        case 3 -> alterar();
                        case 4 -> excluir();
                        case 0 -> System.out.println("Saindo...");
                        default -> System.out.println("Opção inválida!");
                    }
                } else {
                    System.out.println("\n[!] ACESSO NEGADO: Seu cargo não permite esta função.");
                }
            } catch (VoltarMenuException v) {
                System.out.println("\n[!] Operação cancelada. Voltando ao menu...");
            } catch (Exception e) {
                System.out.println("[!] Erro na entrada de dados.");
            }
        }
    }

    // --- SISTEMA DE LOGIN ---
    private static boolean realizarLogin() {
        System.out.println("********** ACESSO AO SISTEMA RH **********");
        System.out.print("Login: ");
        String login = sc.nextLine();
        System.out.print("Senha: ");
        String senha = sc.nextLine();

        if (login.equals("admin.rh") && senha.equals("MasterRh2024")) {
            nivelAcesso = 1; return true;
        } else if (login.equals("operador.rh") && senha.equals("Rh@123")) {
            nivelAcesso = 2; return true;
        } else if (login.equals("suporte.rh") && senha.equals("rh2024")) {
            nivelAcesso = 3; return true;
        }
        return false;
    }

    private static void exibirMenuPorNivel() {
        System.out.println("\n--- MENU PRINCIPAL ---");
        System.out.print("1-Cadastrar");
        if (nivelAcesso <= 2) System.out.print(" | 2-Listar");
        if (nivelAcesso == 1) System.out.print(" | 3-Alterar | 4-Excluir");
        System.out.println(" | 0-Sair");
    }

    private static boolean temPermissao(int opcao) {
        if (opcao == 0) return true;
        return switch (nivelAcesso) {
            case 1 -> true;
            case 2 -> (opcao == 1 || opcao == 2);
            case 3 -> (opcao == 1);
            default -> false;
        };
    }

    // --- MÉTODOS DE SUPORTE (O que estava faltando) ---
    private static String ler(String label) {
        System.out.print(label + " (ou '0' p/ cancelar): ");
        String text = sc.nextLine();
        if (text.equals("0")) throw new VoltarMenuException();
        return text;
    }

    private static String editar(String label, String atual) {
        System.out.print(label + " [" + atual + "] (Enter p/ manter ou novo): ");
        String text = sc.nextLine();
        if (text.equals("0")) throw new VoltarMenuException();
        return text.trim().isEmpty() ? atual : text;
    }

    private static double formatar(String v) {
        return Double.parseDouble(v.replace(".", "").replace(",", "."));
    }

    // --- FUNCIONALIDADES ---
    private static void cadastrar() {
        String n = ler("Nome");
        String c = ler("CPF (xxx.xxx.xxx-xx)");
        String est = ler("Estado");
        String cap = ler("Capital");
        String cep = ler("CEP");
        String end = ler("Endereço");
        String tel = ler("Telefone");
        String set = ler("Setor");

        System.out.print("Tipo (1-Assalariado, 2-Horista): ");
        int t = Integer.parseInt(sc.nextLine());
        
        if (t == 1) {
            double sal = formatar(ler("Salário"));
            dao.cadastrar(new Assalariado(n, c, est, cap, cep, end, tel, set, sal));
        } else {
            double vh = formatar(ler("Valor Hora"));
            dao.cadastrar(new Horista(n, c, est, cap, cep, end, tel, set, 0, vh));
        }
    }

    private static void listar() {
        System.out.println("\n--- LISTA ---");
        dao.listar().forEach(Funcionario::exibirDados);
    }

    private static void alterar() {
        System.out.print("CPF para alterar: ");
        String cpf = sc.nextLine();
        Funcionario f = dao.buscarPorCpf(cpf);
        if (f == null) { System.out.println("Não encontrado!"); return; }

        String est = editar("Estado", f.getEstado());
        String cap = editar("Capital", f.getCapital());
        String cep = editar("CEP", f.getCEP());
        String end = editar("Endereco", f.getEndereco());
        String tel = editar("Telefone", f.getTelefone());
        String set = editar("Setor", f.getSetor());
        
        double vAtual = (f instanceof Assalariado) ? ((Assalariado)f).getSalario() : ((Horista)f).getValorHora();
        double vFinal = formatar(editar("Salário/VH", String.valueOf(vAtual)));

        System.out.print("Confirmar? (S/N): ");
        if (sc.nextLine().equalsIgnoreCase("S")) {
            dao.atualizar(new Assalariado(f.getNome(), cpf, est, cap, cep, end, tel, set, vFinal));
        }
    }

    private static void excluir() {
        System.out.print("CPF para excluir: ");
        String cpf = sc.nextLine();
        Funcionario f = dao.buscarPorCpf(cpf);
        if (f == null) { System.out.println("Não encontrado!"); return; }

        System.out.println("\n--- DADOS PARA CONFIRMAÇÃO ---");
        f.exibirDados();
        System.out.println("Endereço: " + f.getEndereco() + ", " + f.getCapital() + "/" + f.getEstado());
        
        System.out.print("\nVOCÊ DESEJA EXCLUIR? (S/N): ");
        if (sc.nextLine().equalsIgnoreCase("S")) {
            dao.excluir(cpf);
            System.out.println(">>> Excluído!");
        }
    }
}