package br.com.empresa.model;

public class Horista extends Funcionario {
    private double horasTrabalhadas, valorHora;

    // 1. O construtor deve receber as 7 Strings do pai + os dados de horista (h, v)
    public Horista(String n, String c, String est, String cap, String cep, String end, String tel, String s, double h, double v) {
        
        // 2. O super DEVE passar exatamente os 7 parâmetros na ordem definida no pai
        super(n, c, est, cap, cep, end, tel, s); 
        
        this.horasTrabalhadas = h; 
        this.valorHora = v;
    }

    public double getValorHora() {
        return valorHora;
    }

    @Override 
    public double calcularPagamento() { 
        return horasTrabalhadas * valorHora; 
    }

    @Override
    public void aplicarAumento(double p) {
        valorHora += valorHora * (p / 100.0); 
    }
}