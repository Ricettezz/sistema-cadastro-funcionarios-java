package com.cadastro.cadastro;

import com.cadastro.dao.FuncionarioDAO;
import com.cadastro.model.Funcionario;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        FuncionarioDAO funcionarioDAO = new FuncionarioDAO();

        int opcao;

        do {

            System.out.println();
            System.out.println("===== SISTEMA DE FUNCIONÁRIOS =====");
            System.out.println("1 - Cadastrar funcionário");
            System.out.println("2 - Listar funcionários");
            System.out.println("3 - Buscar funcionário por ID");
            System.out.println("4 - Atualizar funcionário");
            System.out.println("5 - Excluir funcionário");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");

            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {

                case 1:

                    System.out.println("\n===== CADASTRAR FUNCIONÁRIO =====");

                    System.out.print("Nome: ");
                    String nome = scanner.nextLine();

                    System.out.print("Email: ");
                    String email = scanner.nextLine();

                    System.out.print("Cargo: ");
                    String cargo = scanner.nextLine();

                    System.out.print("Salário: ");
                    double salario = scanner.nextDouble();
                    scanner.nextLine();

                    Funcionario funcionario = new Funcionario(
                            nome,
                            email,
                            cargo,
                            salario
                    );

                    funcionarioDAO.cadastrar(funcionario);

                    break;

                case 2:

                    System.out.println("\n===== FUNCIONÁRIOS CADASTRADOS =====");

                    for (Funcionario funcionarioLista : funcionarioDAO.listar()) {

                        System.out.println("ID: " + funcionarioLista.getId());
                        System.out.println("Nome: " + funcionarioLista.getNome());
                        System.out.println("Email: " + funcionarioLista.getEmail());
                        System.out.println("Cargo: " + funcionarioLista.getCargo());
                        System.out.println("Salário: " + funcionarioLista.getSalario());
                        System.out.println("----------------------------");
                    }

                    break;

                case 3:

                    System.out.println("\n===== BUSCAR FUNCIONÁRIO =====");

                    System.out.print("Digite o ID do funcionário: ");
                    int idBusca = scanner.nextInt();
                    scanner.nextLine();

                    Funcionario funcionarioEncontrado = funcionarioDAO.buscarPorId(idBusca);

                    if (funcionarioEncontrado != null) {

                        System.out.println("\nFuncionário encontrado!");
                        System.out.println("ID: " + funcionarioEncontrado.getId());
                        System.out.println("Nome: " + funcionarioEncontrado.getNome());
                        System.out.println("Email: " + funcionarioEncontrado.getEmail());
                        System.out.println("Cargo: " + funcionarioEncontrado.getCargo());
                        System.out.println("Salário: " + funcionarioEncontrado.getSalario());

                    } else {

                        System.out.println("Funcionário não encontrado.");
                    }

                    break;

                case 4:

                    System.out.println("\n===== ATUALIZAR FUNCIONÁRIO =====");

                    System.out.print("Digite o ID do funcionário: ");
                    int idAtualizar = scanner.nextInt();
                    scanner.nextLine();

                    Funcionario funcionarioAtualizar = funcionarioDAO.buscarPorId(idAtualizar);

                    if (funcionarioAtualizar != null) {

                        System.out.print("Novo nome: ");
                        funcionarioAtualizar.setNome(scanner.nextLine());

                        System.out.print("Novo email: ");
                        funcionarioAtualizar.setEmail(scanner.nextLine());

                        System.out.print("Novo cargo: ");
                        funcionarioAtualizar.setCargo(scanner.nextLine());

                        System.out.print("Novo salário: ");
                        funcionarioAtualizar.setSalario(scanner.nextDouble());
                        scanner.nextLine();

                        funcionarioDAO.atualizar(funcionarioAtualizar);

                    } else {

                        System.out.println("Funcionário não encontrado.");
                    }

                    break;

                case 5:

                    System.out.println("\n===== EXCLUIR FUNCIONÁRIO =====");

                    System.out.print("Digite o ID do funcionário: ");
                    int idExcluir = scanner.nextInt();
                    scanner.nextLine();

                    Funcionario funcionarioExcluir = funcionarioDAO.buscarPorId(idExcluir);

                    if (funcionarioExcluir != null) {

                        System.out.println("\nFuncionário encontrado:");
                        System.out.println("ID: " + funcionarioExcluir.getId());
                        System.out.println("Nome: " + funcionarioExcluir.getNome());
                        System.out.println("Email: " + funcionarioExcluir.getEmail());
                        System.out.println("Cargo: " + funcionarioExcluir.getCargo());
                        System.out.println("Salário: " + funcionarioExcluir.getSalario());

                        System.out.print("\nTem certeza que deseja excluir? (S/N): ");
                        String confirmacao = scanner.nextLine();

                        if (confirmacao.equalsIgnoreCase("S")) {

                            funcionarioDAO.excluir(idExcluir);

                        } else {

                            System.out.println("Exclusão cancelada.");
                        }

                    } else {

                        System.out.println("Funcionário não encontrado.");
                    }

                    break;

                case 0:
                    System.out.println("Encerrando sistema...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);

        scanner.close();
    }
}