package Main;



import Main.Funcionario;


public class Gerente extends Funcionario{
    
    private double bonusAnual;
    
    public Gerente(String nome, double salario, double bonusAnual) {
        super(nome, salario);
        this.bonusAnual = bonusAnual;
    }

    public double getBonusAnual() {
        return bonusAnual;
    }

    public void setBonusAnual(double bonusAnual) {
        this.bonusAnual = bonusAnual;
    }
    
    public void ExibirInfo(){
        System.out.println("Nome: " + this.getNome() + ", salario " +  this.getSalario() + "e bonus anual: " + this.bonusAnual);
    }
    
}
