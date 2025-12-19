package br.com.empresa.model;

public class Assalariado extends Funcionario {
    private double salario;


    public Assalariado(String n, String c, String est, String cap, String cep, String end, String tel, String s, double sal) {
        super(n, c, est, cap, cep, end, tel, s);     
        this.salario = sal;
    }
    public double getSalario() {
        return salario;
    }
    @Override public double calcularPagamento() {
        return salario; 
    }
    @Override public void aplicarAumento(double p) { 
        salario += salario * (p / 100.0);
    }
}