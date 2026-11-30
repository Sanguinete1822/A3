package pacotes;

import org.jline.terminal.Terminal;
import org.jline.terminal.TerminalBuilder;
import org.jline.terminal.Attributes;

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
