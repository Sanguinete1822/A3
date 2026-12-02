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
        System.out.println("""
                
                
                                                                            _________
                                                                           /   FASE  \\                        \s
                                                                          | BLOQUEADA |
                                                                           \\_________/
                                                                                |
                                                                               / \\
                                                                     _________     _________
                                                                    /   FASE  \\   /   FASE  \\
                                                                   | BLOQUEADA | | BLOQUEADA |
                                                                    \\_________/   \\_________/
                                                                 /         \\         /      \\
                                                            _________       _________        _________
                                                           /   FASE  \\     /   FASE  \\      /   FASE  \\                   \s
                                                          | BLOQUEADA |   | BLOQUEADA |    | BLOQUEADA |
                                                           \\_________/     \\_________/      \\_________/
                                                                       \\ /      |       \\ /
                                                                  ________      |     ________\s
                                                                 /   FASE  \\    |    /   FASE  \\
                                                                | BLOQUEADA |   |   | BLOQUEADA |
                                                                 \\_________/    |    \\_________/
                                                                          \\     |     /
                                                                            ________
                                                                           /   FASE  \\
                                                                          | BLOQUEADA |
                                                                           \\_________/
                
                
                
                
                """);

    }


}
