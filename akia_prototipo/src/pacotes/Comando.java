package pacotes;

public class Comando {
    private String nome;
    private String nivel_exigido;
    public Comando(String nome, String nivel_exigido){
        this.nome= nome;
        this.nivel_exigido = nivel_exigido;
    }
    public String getNome(){
        return nome;
    }
    public String getN_exigido(){
        return nivel_exigido;
    }
}
