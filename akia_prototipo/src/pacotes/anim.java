package pacotes;

public class anim {
    public anim(){
    }
    String texto;
    static void animar(String texto) throws InterruptedException {
        char[] caracteres = texto.toCharArray();
        for (char carac:caracteres){
            System.out.print(carac);
            Thread.sleep(500);
        }
    }
}
