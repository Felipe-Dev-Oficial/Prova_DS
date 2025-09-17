/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Main;

/**
 *
 * @author Admin
 */
public class Animal {
    private String nome;
    private double peso;
    private double altura;
    private double imc;

    public Animal(String nome, double peso, double altura) {
        this.nome = nome;
        this.peso = peso;
        this.altura = altura;
    }
    
    public double Calcular_imc(){
     return (this.peso/(this.altura*this.altura));
    }
    public void ExibirInfo(){
        System.out.println("Nome: " + this.nome + ", Peso: " + this.peso + ", Altura: " + this.altura + "e Imc: " + Calcular_imc());
    }
}
