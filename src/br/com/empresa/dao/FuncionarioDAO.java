package br.com.empresa.dao;

import br.com.empresa.factory.ConnectionFactory;
import br.com.empresa.model.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FuncionarioDAO {

    public void cadastrar(Funcionario f) {
        String sql = "INSERT INTO funcionarios (nome, cpf, estado, capital, cep, endereco, telefone, setor, tipo, salario_ou_valorhora) VALUES (?,?,?,?,?,?,?,?,?,?)";
        persistir(sql, f, true);
    }

    public void atualizar(Funcionario f) {
        String sql = "UPDATE funcionarios SET estado=?, capital=?, cep=?, endereco=?, telefone=?, setor=?, tipo=?, salario_ou_valorhora=? WHERE cpf=?";
        persistir(sql, f, false);
    }

    private void persistir(String sql, Funcionario f, boolean isInsert) {
        try (Connection conn = ConnectionFactory.createConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            if (isInsert) {
                stmt.setString(1, f.getNome());
                stmt.setString(2, f.getCpf());
                stmt.setString(3, f.getEstado());
                stmt.setString(4, f.getCapital());
                stmt.setString(5, f.getCEP());
                stmt.setString(6, f.getEndereco());
                stmt.setString(7, f.getTelefone());
                stmt.setString(8, f.getSetor());
                stmt.setString(9, (f instanceof Assalariado) ? "Assalariado" : "Horista");
                stmt.setDouble(10, (f instanceof Assalariado) ? ((Assalariado)f).getSalario() : ((Horista)f).getValorHora());
            } else {
                stmt.setString(1, f.getEstado());
                stmt.setString(2, f.getCapital());
                stmt.setString(3, f.getCEP());
                stmt.setString(4, f.getEndereco());
                stmt.setString(5, f.getTelefone());
                stmt.setString(6, f.getSetor());
                stmt.setString(7, (f instanceof Assalariado) ? "Assalariado" : "Horista");
                stmt.setDouble(8, (f instanceof Assalariado) ? ((Assalariado)f).getSalario() : ((Horista)f).getValorHora());
                stmt.setString(9, f.getCpf());
            }
            stmt.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public Funcionario buscarPorCpf(String cpf) {
        String sql = "SELECT * FROM funcionarios WHERE cpf = ?";
        try (Connection conn = ConnectionFactory.createConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, cpf);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                String tipo = rs.getString("tipo");
                if (tipo.equals("Assalariado")) {
                    return new Assalariado(rs.getString("nome"), rs.getString("cpf"), rs.getString("estado"), rs.getString("capital"), rs.getString("cep"), rs.getString("endereco"), rs.getString("telefone"), rs.getString("setor"), rs.getDouble("salario_ou_valorhora"));
                } else {
                    return new Horista(rs.getString("nome"), rs.getString("cpf"), rs.getString("estado"), rs.getString("capital"), rs.getString("cep"), rs.getString("endereco"), rs.getString("telefone"), rs.getString("setor"), 0, rs.getDouble("salario_ou_valorhora"));
                }
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return null;
    }

    public List<Funcionario> listar() {
        List<Funcionario> lista = new ArrayList<>();
        String sql = "SELECT * FROM funcionarios";
        try (Connection conn = ConnectionFactory.createConnection();
             ResultSet rs = conn.createStatement().executeQuery(sql)) {
            while (rs.next()) {
                if (rs.getString("tipo").equals("Assalariado")) {
                    lista.add(new Assalariado(rs.getString("nome"), rs.getString("cpf"), rs.getString("estado"), rs.getString("capital"), rs.getString("cep"), rs.getString("endereco"), rs.getString("telefone"), rs.getString("setor"), rs.getDouble("salario_ou_valorhora")));
                } else {
                    lista.add(new Horista(rs.getString("nome"), rs.getString("cpf"), rs.getString("estado"), rs.getString("capital"), rs.getString("cep"), rs.getString("endereco"), rs.getString("telefone"), rs.getString("setor"), 0, rs.getDouble("salario_ou_valorhora")));
                }
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return lista;
    }

    public void excluir(String cpf) {
        String sql = "DELETE FROM funcionarios WHERE cpf = ?";
        try (Connection conn = ConnectionFactory.createConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, cpf);
            stmt.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }
}