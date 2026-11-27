package pacotes;

public class Pause {
    public int tecla;
    public Pause(int tecla){
        tecla = this.tecla;
        exibirTecla();
    }
    public void exibirTecla(){
        System.out.println("pressionou:" + tecla);
    }
}
