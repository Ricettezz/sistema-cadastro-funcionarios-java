package com.cadastro.cadastro;

import com.cadastro.dao.FuncionarioDAO;
import com.cadastro.model.Funcionario;

import java.util.InputMismatchException;
import java.util.List;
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
            System.out.println("4 - Buscar funcionário por Nome");
            System.out.println("5 - Atualizar funcionário");
            System.out.println("6 - Excluir funcionário");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");

            try {

                opcao = scanner.nextInt();
                scanner.nextLine();

            } catch (InputMismatchException e) {

                System.out.println("Digite apenas números.");
                scanner.nextLine();
                opcao = -1;
                continue;
            }

            switch (opcao) {

                // =========================
                // CADASTRAR
                // =========================

                case 1:

                    System.out.println("\n===== CADASTRAR FUNCIONÁRIO =====");

                    System.out.print("Nome: ");
                    String nome = scanner.nextLine();

                    while (nome.isBlank()) {

                        System.out.print(
                                "Nome não pode ficar vazio. Digite novamente: "
                        );

                        nome = scanner.nextLine();
                    }

                    System.out.print("Email: ");
                    String email = scanner.nextLine();

                    while (!email.contains("@")) {

                        System.out.print(
                                "E-mail inválido. Digite novamente: "
                        );

                        email = scanner.nextLine();
                    }

                    System.out.print("Cargo: ");
                    String cargo = scanner.nextLine();

                    while (cargo.isBlank()) {

                        System.out.print(
                                "Cargo não pode ficar vazio. Digite novamente: "
                        );

                        cargo = scanner.nextLine();
                    }

                    double salario;

                    while (true) {

                        try {

                            System.out.print("Salário: ");
                            salario = scanner.nextDouble();
                            scanner.nextLine();

                            if (salario < 0) {

                                System.out.println(
                                        "O salário não pode ser negativo."
                                );

                                continue;
                            }

                            break;

                        } catch (InputMismatchException e) {

                            System.out.println(
                                    "Digite um valor numérico válido."
                            );

                            scanner.nextLine();
                        }
                    }

                    Funcionario funcionario = new Funcionario(
                            nome,
                            email,
                            cargo,
                            salario
                    );

                    funcionarioDAO.cadastrar(funcionario);

                    break;


                // =========================
                // LISTAR
                // =========================

                case 2:

                    System.out.println(
                            "\n===== FUNCIONÁRIOS CADASTRADOS ====="
                    );

                    List<Funcionario> funcionarios = funcionarioDAO.listar();

                    if (funcionarios.isEmpty()) {

                        System.out.println(
                                "Nenhum funcionário cadastrado."
                        );

                    } else {

                        for (Funcionario funcionarioLista : funcionarios) {

                            System.out.println(
                                    "----------------------------"
                            );

                            System.out.println(
                                    "ID: " + funcionarioLista.getId()
                            );

                            System.out.println(
                                    "Nome: " + funcionarioLista.getNome()
                            );

                            System.out.println(
                                    "Email: " + funcionarioLista.getEmail()
                            );

                            System.out.println(
                                    "Cargo: " + funcionarioLista.getCargo()
                            );

                            System.out.println(
                                    "Salário: " + funcionarioLista.getSalario()
                            );
                        }

                        System.out.println(
                                "----------------------------"
                        );
                    }

                    break;


                // =========================
                // BUSCAR POR ID
                // =========================

                case 3:

                    System.out.println(
                            "\n===== BUSCAR FUNCIONÁRIO POR ID ====="
                    );

                    int idBusca;

                    while (true) {

                        try {

                            System.out.print(
                                    "Digite o ID do funcionário: "
                            );

                            idBusca = scanner.nextInt();
                            scanner.nextLine();

                            break;

                        } catch (InputMismatchException e) {

                            System.out.println(
                                    "Digite um ID válido."
                            );

                            scanner.nextLine();
                        }
                    }

                    Funcionario funcionarioEncontrado =
                            funcionarioDAO.buscarPorId(idBusca);

                    if (funcionarioEncontrado != null) {

                        System.out.println(
                                "\nFuncionário encontrado!"
                        );

                        System.out.println(
                                "----------------------------"
                        );

                        System.out.println(
                                "ID: " + funcionarioEncontrado.getId()
                        );

                        System.out.println(
                                "Nome: " + funcionarioEncontrado.getNome()
                        );

                        System.out.println(
                                "Email: " + funcionarioEncontrado.getEmail()
                        );

                        System.out.println(
                                "Cargo: " + funcionarioEncontrado.getCargo()
                        );

                        System.out.println(
                                "Salário: "
                                        + funcionarioEncontrado.getSalario()
                        );

                        System.out.println(
                                "----------------------------"
                        );

                    } else {

                        System.out.println(
                                "Funcionário não encontrado."
                        );
                    }

                    break;


                // =========================
                // BUSCAR POR NOME
                // =========================

                case 4:

                    System.out.println(
                            "\n===== BUSCAR FUNCIONÁRIO POR NOME ====="
                    );

                    System.out.print("Digite o nome: ");
                    String nomeBusca = scanner.nextLine();

                    List<Funcionario> funcionariosEncontrados =
                            funcionarioDAO.buscarPorNome(nomeBusca);

                    if (funcionariosEncontrados.isEmpty()) {

                        System.out.println(
                                "Nenhum funcionário encontrado."
                        );

                    } else {

                        System.out.println(
                                "\nFuncionários encontrados:"
                        );

                        for (
                                Funcionario funcionarioNome
                                : funcionariosEncontrados
                        ) {

                            System.out.println(
                                    "----------------------------"
                            );

                            System.out.println(
                                    "ID: " + funcionarioNome.getId()
                            );

                            System.out.println(
                                    "Nome: " + funcionarioNome.getNome()
                            );

                            System.out.println(
                                    "Email: " + funcionarioNome.getEmail()
                            );

                            System.out.println(
                                    "Cargo: " + funcionarioNome.getCargo()
                            );

                            System.out.println(
                                    "Salário: "
                                            + funcionarioNome.getSalario()
                            );
                        }

                        System.out.println(
                                "----------------------------"
                        );
                    }

                    break;


                // =========================
                // ATUALIZAR
                // =========================

                case 5:

                    System.out.println(
                            "\n===== ATUALIZAR FUNCIONÁRIO ====="
                    );

                    int idAtualizar;

                    while (true) {

                        try {

                            System.out.print(
                                    "Digite o ID do funcionário: "
                            );

                            idAtualizar = scanner.nextInt();
                            scanner.nextLine();

                            break;

                        } catch (InputMismatchException e) {

                            System.out.println(
                                    "Digite um ID válido."
                            );

                            scanner.nextLine();
                        }
                    }

                    Funcionario funcionarioAtualizar =
                            funcionarioDAO.buscarPorId(idAtualizar);

                    if (funcionarioAtualizar != null) {

                        System.out.println(
                                "\nFuncionário encontrado!"
                        );

                        System.out.println(
                                "Nome atual: "
                                        + funcionarioAtualizar.getNome()
                        );

                        System.out.println(
                                "Email atual: "
                                        + funcionarioAtualizar.getEmail()
                        );

                        System.out.println(
                                "Cargo atual: "
                                        + funcionarioAtualizar.getCargo()
                        );

                        System.out.println(
                                "Salário atual: "
                                        + funcionarioAtualizar.getSalario()
                        );

                        // NOVO NOME

                        System.out.print("\nNovo nome: ");
                        String novoNome = scanner.nextLine();

                        while (novoNome.isBlank()) {

                            System.out.print(
                                    "Nome não pode ficar vazio. "
                                            + "Digite novamente: "
                            );

                            novoNome = scanner.nextLine();
                        }

                        funcionarioAtualizar.setNome(novoNome);

                        // NOVO EMAIL

                        System.out.print("Novo email: ");
                        String novoEmail = scanner.nextLine();

                        while (!novoEmail.contains("@")) {

                            System.out.print(
                                    "E-mail inválido. Digite novamente: "
                            );

                            novoEmail = scanner.nextLine();
                        }

                        funcionarioAtualizar.setEmail(novoEmail);

                        // NOVO CARGO

                        System.out.print("Novo cargo: ");
                        String novoCargo = scanner.nextLine();

                        while (novoCargo.isBlank()) {

                            System.out.print(
                                    "Cargo não pode ficar vazio. "
                                            + "Digite novamente: "
                            );

                            novoCargo = scanner.nextLine();
                        }

                        funcionarioAtualizar.setCargo(novoCargo);

                        // NOVO SALÁRIO

                        double novoSalario;

                        while (true) {

                            try {

                                System.out.print("Novo salário: ");

                                novoSalario = scanner.nextDouble();
                                scanner.nextLine();

                                if (novoSalario < 0) {

                                    System.out.println(
                                            "O salário não pode ser negativo."
                                    );

                                    continue;
                                }

                                break;

                            } catch (InputMismatchException e) {

                                System.out.println(
                                        "Digite um valor numérico válido."
                                );

                                scanner.nextLine();
                            }
                        }

                        funcionarioAtualizar.setSalario(novoSalario);

                        funcionarioDAO.atualizar(
                                funcionarioAtualizar
                        );

                    } else {

                        System.out.println(
                                "Funcionário não encontrado."
                        );
                    }

                    break;


                // =========================
                // EXCLUIR
                // =========================

                case 6:

                    System.out.println(
                            "\n===== EXCLUIR FUNCIONÁRIO ====="
                    );

                    int idExcluir;

                    while (true) {

                        try {

                            System.out.print(
                                    "Digite o ID do funcionário: "
                            );

                            idExcluir = scanner.nextInt();
                            scanner.nextLine();

                            break;

                        } catch (InputMismatchException e) {

                            System.out.println(
                                    "Digite um ID válido."
                            );

                            scanner.nextLine();
                        }
                    }

                    Funcionario funcionarioExcluir =
                            funcionarioDAO.buscarPorId(idExcluir);

                    if (funcionarioExcluir != null) {

                        System.out.println(
                                "\nFuncionário encontrado:"
                        );

                        System.out.println(
                                "----------------------------"
                        );

                        System.out.println(
                                "ID: " + funcionarioExcluir.getId()
                        );

                        System.out.println(
                                "Nome: " + funcionarioExcluir.getNome()
                        );

                        System.out.println(
                                "Email: " + funcionarioExcluir.getEmail()
                        );

                        System.out.println(
                                "Cargo: " + funcionarioExcluir.getCargo()
                        );

                        System.out.println(
                                "Salário: " + funcionarioExcluir.getSalario()
                        );

                        System.out.println(
                                "----------------------------"
                        );

                        System.out.print(
                                "\nTem certeza que deseja excluir? (S/N): "
                        );

                        String confirmacao = scanner.nextLine();

                        if (confirmacao.equalsIgnoreCase("S")) {

                            funcionarioDAO.excluir(idExcluir);

                        } else {

                            System.out.println(
                                    "Exclusão cancelada."
                            );
                        }

                    } else {

                        System.out.println(
                                "Funcionário não encontrado."
                        );
                    }

                    break;


                // =========================
                // SAIR
                // =========================

                case 0:

                    System.out.println(
                            "Encerrando sistema..."
                    );

                    break;


                // =========================
                // OPÇÃO INVÁLIDA
                // =========================

                default:

                    System.out.println(
                            "Opção inválida!"
                    );
            }

        } while (opcao != 0);

        scanner.close();
    }
}