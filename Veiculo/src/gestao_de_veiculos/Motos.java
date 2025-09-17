/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestao_de_veiculos;

import gestao_de_veiculos.genericos.Veiculos;

/**
 *
 * @author Admin
 */
public class Motos extends Veiculos {

    public Motos(String modelo, String placa, double cap_carga) {
        super(modelo, placa, cap_carga);
        this.tipodeveiculo = "Motos";
    }
}
