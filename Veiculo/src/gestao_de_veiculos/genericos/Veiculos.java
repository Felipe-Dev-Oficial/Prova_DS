package gestao_de_veiculos.genericos;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Admin
 */
public class Veiculos {
    protected String modelo;
    protected  String placa;
    protected  double cap_carga;
    protected String tipodeveiculo;

    public Veiculos(String modelo, String placa, double cap_carga) {
        this.modelo = modelo;
        this.placa = placa;
        this.cap_carga = cap_carga;
    }

    public Veiculos() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    public void ExibirInfo(){
         System.out.println("Modelo: " + this.modelo + ", Placa: " + this.placa + ", Capacidade de Carga: " + this.cap_carga + ", Tipo de Veículo " + this.tipodeveiculo + "\n");
    }

    public String getModelo() {
        return modelo;
    }

    public String getPlaca() {
        return placa;
    }

    public double getCap_carga() {
        return cap_carga;
    }

    public String tipodeveiculo() {
        return tipodeveiculo;
    }
    

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public void setCap_carga(double cap_carga) {
        this.cap_carga = cap_carga;
    }

    public void setTipodeveiculo(String tipodeveiculo) {
        this.tipodeveiculo = tipodeveiculo;
    }
    
}
