/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Main;

import gestao_de_veiculos.Carros.Carro;
import gestao_de_veiculos.Motos;


public class Main {
    public static void main(String[] args) {
    
        Carro corsa = new Carro("Corsa", "111ppp", 90.5);
        corsa.ExibirInfo();
        
        Motos intruder = new Motos("Intruder", "222ppp", 90.4);
        intruder.ExibirInfo();
        
        Animal zebra = new Animal("Zebra do madagascar", 9, 9);
        zebra.ExibirInfo();
        
        Cliente rogerinho = new Cliente("Rogerinho", "12345678901", "Rua dos bobos n0");
        rogerinho.ExibirInfo();
        
        Gerente jeremias = new Gerente("jeremias", 1230, 12);
        jeremias.ExibirInfo();
        
        Desenvolvedor felipe = new Desenvolvedor("Felipe", 1000000, "Java");
        felipe.ExibirInfo();
        
        Usuario arthur = new Usuario("Arthur", "Aluno");
        arthur.ExibirInfo();
        arthur.CalcularDevolucao();
             
    }
}
