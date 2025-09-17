package Main;


import Main.Funcionario;


public class Desenvolvedor extends Funcionario {
    
    private String linguagem;
    
    public Desenvolvedor(String nome, double salario, String linguagem) {
        super(nome, salario);
        this.linguagem = linguagem;
    }

    public String getLinguagem() {
        return linguagem;
    }

    public void setLinguagem(String linguagem) {
        this.linguagem = linguagem;
    }
    
    public void ExibirInfo(){
        System.out.println("Nome: " + this.getNome() + ", salario: " + this.getSalario() + "e linguagem: " + this.linguagem);
    }
    
    
    
}
