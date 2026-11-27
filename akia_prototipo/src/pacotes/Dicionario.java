package pacotes;

import java.util.ArrayList;
import java.util.List;

public class Dicionario {
    public Comando getComandos(BDD p){
        List<Comando> dic_comandos = new ArrayList<>();
        dic_comandos.add(new Comando("Scanner",1));
        for (Comando comandos :dic_comandos){
            if (comandos.getN_exigido() <= p.nivel){
                System.out.println();
            }else{
                System.out.println("INDISPONÍVEL");
            }
        }
        String comandos =
    }
}
