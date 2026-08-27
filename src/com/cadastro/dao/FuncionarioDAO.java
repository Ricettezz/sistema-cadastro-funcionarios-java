package com.cadastro.dao;

import com.cadastro.database.Conexao;
import com.cadastro.model.Funcionario;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class FuncionarioDAO {

    public void cadastrar(Funcionario funcionario) {

        String sql = """
                INSERT INTO funcionarios
                (nome, email, cargo, salario)
                VALUES (?, ?, ?, ?)
                """;

        try (Connection conexao = Conexao.conectar();
             PreparedStatement comando = conexao.prepareStatement(sql)) {

            comando.setString(1, funcionario.getNome());
            comando.setString(2, funcionario.getEmail());
            comando.setString(3, funcionario.getCargo());
            comando.setDouble(4, funcionario.getSalario());

            comando.executeUpdate();

            System.out.println("Funcionário cadastrado com sucesso!");

        } catch (SQLException e) {

            System.out.println("Erro ao cadastrar funcionário.");
            e.printStackTrace();
        }
    }

    public List<Funcionario> listar() {

        List<Funcionario> funcionarios = new ArrayList<>();

        String sql = "SELECT * FROM funcionarios";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement comando = conexao.prepareStatement(sql);
             ResultSet resultado = comando.executeQuery()) {

            while (resultado.next()) {

                Funcionario funcionario = new Funcionario(
                        resultado.getInt("id"),
                        resultado.getString("nome"),
                        resultado.getString("email"),
                        resultado.getString("cargo"),
                        resultado.getDouble("salario")
                );

                funcionarios.add(funcionario);
            }

        } catch (SQLException e) {

            System.out.println("Erro ao listar funcionários.");
            e.printStackTrace();
        }

        return funcionarios;
    }public Funcionario buscarPorId(int id) {

        String sql = "SELECT * FROM funcionarios WHERE id = ?";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement comando = conexao.prepareStatement(sql)) {

            comando.setInt(1, id);

            ResultSet resultado = comando.executeQuery();

            if (resultado.next()) {

                return new Funcionario(
                        resultado.getInt("id"),
                        resultado.getString("nome"),
                        resultado.getString("email"),
                        resultado.getString("cargo"),
                        resultado.getDouble("salario")
                );
            }

        } catch (SQLException e) {

            System.out.println("Erro ao buscar funcionário.");
            e.printStackTrace();
        }

        return null;
    }public void atualizar(Funcionario funcionario) {

        String sql = """
            UPDATE funcionarios
            SET nome = ?, email = ?, cargo = ?, salario = ?
            WHERE id = ?
            """;

        try (Connection conexao = Conexao.conectar();
             PreparedStatement comando = conexao.prepareStatement(sql)) {

            comando.setString(1, funcionario.getNome());
            comando.setString(2, funcionario.getEmail());
            comando.setString(3, funcionario.getCargo());
            comando.setDouble(4, funcionario.getSalario());
            comando.setInt(5, funcionario.getId());

            int linhasAlteradas = comando.executeUpdate();

            if (linhasAlteradas > 0) {
                System.out.println("Funcionário atualizado com sucesso!");
            } else {
                System.out.println("Funcionário não encontrado.");
            }

        } catch (SQLException e) {
            System.out.println("Erro ao atualizar funcionário.");
            e.printStackTrace();
        }
    }public void excluir(int id) {

        String sql = "DELETE FROM funcionarios WHERE id = ?";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement comando = conexao.prepareStatement(sql)) {

            comando.setInt(1, id);

            int linhasExcluidas = comando.executeUpdate();

            if (linhasExcluidas > 0) {
                System.out.println("Funcionário excluído com sucesso!");
            } else {
                System.out.println("Funcionário não encontrado.");
            }

        } catch (SQLException e) {
            System.out.println("Erro ao excluir funcionário.");
            e.printStackTrace();
        }
    }public List<Funcionario> buscarPorNome(String nome) {

        List<Funcionario> funcionarios = new ArrayList<>();

        String sql = "SELECT * FROM funcionarios WHERE nome LIKE ?";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement comando = conexao.prepareStatement(sql)) {

            comando.setString(1, "%" + nome + "%");

            ResultSet resultado = comando.executeQuery();

            while (resultado.next()) {

                Funcionario funcionario = new Funcionario(
                        resultado.getInt("id"),
                        resultado.getString("nome"),
                        resultado.getString("email"),
                        resultado.getString("cargo"),
                        resultado.getDouble("salario")
                );

                funcionarios.add(funcionario);
            }

        } catch (SQLException e) {

            System.out.println("Erro ao buscar funcionário por nome.");
            e.printStackTrace();
        }

        return funcionarios;
    }
}