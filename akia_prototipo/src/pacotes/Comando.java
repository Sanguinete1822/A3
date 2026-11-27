package pacotes;

public class Comando {
    private String nome;
    private int nivel_exigido;
    public Comando(String nome, int nivel_exigido){
        this.nome= nome;
        this.nivel_exigido = nivel_exigido;
    }
    public String getNome(){
        return nome;
    }
    public int getN_exigido(){
        return nivel_exigido;
    }
}
