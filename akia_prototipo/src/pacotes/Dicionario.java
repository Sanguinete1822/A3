package pacotes;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Dicionario {
    static List<Comando> dic_comandos = new ArrayList<>();
    public Comando getComandos(BDD p){
        dic_comandos.add(new Comando("Scanner",1));

        String comandos = "Scanner - Um algoritmo é uma sequência de instruções organizadas para alcançar um objetivo. Assim como na abertura da porta, um programa precisa seguir uma lógica.\n" +
                "\n" +
                "Quando o usuário digita uma informação para o programa, ele está fornecendo dados que poderão ser utilizados pelo sistema.\n" +
                "Por exemplo, em Java, podemos utilizar o Scanner para receber informações digitadas.\n" +
                "\n" +
                "System.out.print(); apresenta uma mensagem na tela. As aspas delimitam o texto e o ponto e vírgula finaliza o comando.";
        return null;
    }
    public static void exibirComandos(){
        int i = 1;
        for (Comando comandos :Dicionario.dic_comandos){
            if (comandos.getN_exigido() <= BDD.nivel){
                System.out.println(i + ")" + comandos.getNome());
            }else{
                System.out.println(i + ")" +"INDISPONÍVEL");
            }
            i++;
        }

    }
}
