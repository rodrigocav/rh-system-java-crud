package br.com.empresa.model;

public abstract class Funcionario {
    private String nome, cpf, estado, capital, cep, endereco, telefone, setor;

    public Funcionario(String nome, String cpf, String estado, String capital, String cep, String endereco, String telefone, String setor) {
        this.nome = nome; this.cpf = cpf; this.estado = estado; this.capital = capital;
        this.cep = cep; this.endereco = endereco; this.telefone = telefone; this.setor = setor;
    }

    public abstract double calcularPagamento();
    public abstract void aplicarAumento(double percentual);

    // Getters necessários para o DAO
    public String getNome() {
        return nome;
    }
    public String getCpf() {
        return cpf;
    }
    public String getEstado() {
        return estado;
    }
    public String getCapital() { 
        return capital; 
    }
    public String getCEP() { 
        return cep; 
    }
    public String getEndereco() { 
        return endereco; 
    }
    public String getTelefone() { 
        return telefone; 
    }
    public String getSetor() {
        return setor; 
    }

    public void exibirDados() {
        System.out.printf("Nome: %-15s | CPF: %-14s | Tel: %-14s | Setor: %-10s | Pago: R$ %.2f\n", 
            nome, cpf, telefone, setor, calcularPagamento());
    }
}