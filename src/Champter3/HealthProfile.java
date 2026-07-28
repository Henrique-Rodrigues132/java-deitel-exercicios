package Champter3;

import java.time.LocalDate;

public class HealthProfile {

    private String nome;
    private String sobrenome;
    private String sexo;

    private int dia;
    private int mes;
    private int ano;

    private double altura;
    private double peso;

    public HealthProfile(
            String nome,
            String sobrenome,
            String sexo,
            int dia,
            int mes,
            int ano,
            double altura,
            double peso
    ) {
        this.nome = nome;
        this.sobrenome = sobrenome;
        this.sexo = sexo;
        this.dia = dia;
        this.mes = mes;
        this.ano = ano;
        this.altura = altura;
        this.peso = peso;
    }

    public void setNome(String nomezin) {
        nome = nomezin;
    }

    public String getNome() {
        return nome;
    }

    public void setSobrenome(String sobrenomezin) {
        sobrenome = sobrenomezin;
    }

    public String getSobrenome() {
        return sobrenome;
    }

    public void setSexo(String sexozin) {
        sexo = sexozin;
    }

    public String getSexo() {
        return sexo;
    }

    public void setDia(int diazin) {
        dia = diazin;
    }

    public int getDia() {
        return dia;
    }

    public void setMes(int meszin) {
        mes = meszin;
    }

    public int getMes() {
        return mes;
    }

    public void setAno(int anozin) {
        ano = anozin;
    }

    public int getAno() {
        return ano;
    }

    public void setAltura(double alturazin) {
        altura = alturazin;
    }

    public double getAltura() {
        return altura;
    }

    public void setPeso(double pezin) {
        peso = pezin;
    }

    public double getPeso() {
        return peso;
    }

    public int calculaIdade() {
        int anoAtual = LocalDate.now().getYear();
        return anoAtual - ano;
    }
}