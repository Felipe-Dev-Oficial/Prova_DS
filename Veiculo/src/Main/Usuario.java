
package Main;


public class Usuario {
    
    private String nome;
    private String tipoDeUsuario;

    public Usuario(String nome, String tipoDeUsuario) {
        this.nome = nome;
        this.tipoDeUsuario = tipoDeUsuario;
    }
    
    public void ExibirInfo(){
        System.out.println("Nome: " + this.nome + "e tipo de usuario: " + this.tipoDeUsuario + "tempo de devolução ");
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getTipoDeUsuario() {
        return tipoDeUsuario;
    }

    public void setTipoDeUsuario(String tipoDeUsuario) {
        this.tipoDeUsuario = tipoDeUsuario;
    }
    
    public void CalcularDevolucao(){
        if(this.tipoDeUsuario == "Professor"){
            System.out.println("30 dias pra devolução");
        } else if (this.tipoDeUsuario == "Aluno"){
            System.out.println("10 dias pra devolução");
    }
    
    }}
