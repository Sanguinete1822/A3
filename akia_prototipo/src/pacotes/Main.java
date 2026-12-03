package pacotes;

import java.util.Scanner;
import pacotes.Menu;
import static pacotes.Cores.*;
import static pacotes.Pause.escutando;
import static pacotes.Pause.fechar;
import static pacotes.ClearConsole.*;
import pacotes.anim;
import static pacotes.anim.*;

public class Main {
    int jogo;

    public Main(int jogo){
        this.jogo = jogo;
    }
    public static void main(String[] args) throws Exception {
        iniciarjogo();
    }

    public static void  iniciarjogo() throws Exception{
        new Pause();
        Scanner sc = new Scanner(System.in);
        Menu men = new Menu();
        carreg();
        System.out.println();
        System.out.print("""
                                                                           
                                                                           /\\
                                                                          /  \\
                                                                     __I_/    \\
                                                                   _|
                                                                 _/
                                                                |
                                       _____                    |
                                      /\\    \\                   |
                                     /**\\____\\                  |
                                   __|__|____|_                 |
                    ._____.___    |       |    |______          |
                    |     |   |   | [  ]  |    |      \\_________|
            .___. I_|_____|___|__ |       |    |      |    |    |
        __  /   \\ |         |    ||       |    |      |    |    |
       |  |/     \\|         |    ||       |    |      |    |    |
_______|__|_______|_________|____||_______|____|______|____|____|
""");
        System.out.println("===========================================");
        System.out.println();

        Ak();

        System.out.println("===========================================");
        System.out.println();

        men.exibirMenu();

        ClearConsole.limpar();
        System.out.println();

        System.out.println();
        System.out.println(negrito + vermelho + "|INICIALIZANDO PROTOCOLO...|" + reset);
        System.out.println();

        anim.animar( negrito + "\t[SISTEMA]\n" +
                azul + "\nIDENTIFICAÇÃO: JIN\n" + reset +
                magenta + "\nVocê é Jin, um contrabandista que sobrevive em uma sociedade devastada por uma catástrofe provocada pelo avanço da Inteligência Artificial.\n" + //
                "\n" + //
                "Após o colapso, a humanidade se dividiu entre aqueles que aderiram à tecnologia e aqueles que decidiram rejeitá-la. Recursos, territórios e oportunidades passaram a ser disputados entre os dois lados.\n" + //
                "\n" + //
                "Agora, Jin tem um objetivo, chegar ao núcleo onde reside a inteligência artificial responsável pela catástrofe e que continua alimentando o conflito.\n" + //
                "\n" + //
                "Para isso, será necessário aprender e aplicar conceitos em Java.\n" + reset);

        anim.animar(magenta + "Durante uma operação de contrabando, você encontrou o Nexus, um dispositivo capaz de armazenar,\n" + //
                "\n" + //
                "interpretar e organizar conhecimentos. Desde então, ele se tornou seu principal recurso para\n" + //
                "\n" + //
                "compreender e interagir com tecnologias desconhecidas.\n" + reset);

        System.out.println("\n" + negrito + azulClaro + "Sua jornada começa agora!\n" + reset);
        System.out.print("[Aperte" + negrito + " ENTER " + reset + "para continuar]");
        sc.nextLine();

        ClearConsole.limpar();
        System.out.println();

        System.out.println();
        System.out.println();

        anim.animar(vermelho + negrito + "[CAPITULO I - PRIMEIRO CONTATO]\n" + reset);
        anim.animar(negrito + "[SISTEMA]\n" + verde + "\nLOCALIZAÇÃO IDENTIFICADA" + reset);
        anim.animar(negrito + "\nLaboratório 01\n" + reset);

        anim.animar(magenta + "Depois de atravessar uma região de instalações abandonadas, você finalmente encontra um laboratório que parece ter permanecido isolado desde o colapso.\n" + //
                "\n" + //
                "Diferentemente dos outros lugares por onde passou, este ainda mantém seus sistemas de segurança ativos.\n" + //
                "\n" + //
                "À sua frente, uma enorme porta metálica impede a entrada. O acesso está bloqueado e não há sinais de funcionamento manual.\n" + //
                "\n" + reset);
        System.out.print("\n[Aperte" + negrito + " ENTER " + reset + "para continuar]");
        sc.nextLine();

        ClearConsole.limpar();
        System.out.println();

        System.out.println("""  
        _______________________________________                                      
           |                      |
           |     _______________  |
           |    |     ......    | |
           |    |  ___________  | |  |SENHA|
           |    | |LABORATORIO| | |   ______
           |    | _____________ | |  |:::|[]|
          [#]   || #### || ####|| |  |:::|##|
                || #### || ####|| |  |___|__|
                || #### || ####|| |
                ||-----]||[----|| |
                || #### || ####|| |  
         -------|| #### || ####|| |------------
                || #### || ####|| |
        ________||______||_____||_|____________
                        """);


        System.out.println(magenta + negrito + "\n- Você tenta acessar a porta." + reset);
        System.out.println(negrito + vermelho + "\n PORTA: ACESSO NEGADO" + reset );

        System.out.println("\n*Orientação: Para burlar a segurança resolva 3 desafios apresentados.");
        System.out.print("\n[Aperte" + negrito + " ENTER " + reset + "para continuar]");
        sc.nextLine();

        ClearConsole.limpar();
        System.out.println();
        System.out.println("Pergunta 1 — Protocolo de acesso\n" + //
                negrito + "CONTATO COM A LÓGICA" + reset);

        System.out.println(negrito + "\n\t[SISTEMA]" + reset);
        System.out.println("\nO sistema está bloqueado. Precisamos seguir uma sequência de ações para liberar a entrada.\"");

        System.out.println(negrito + azul + "\n\t[NEXUS]");
        System.out.println("\nOrientação:" +
                "\nUm algoritmo é uma sequência de instruções " +
                "organizadas para alcançar um objetivo. Assim como na abertura da porta, " +
                "um programa precisa seguir uma lógica." + reset);

        boolean pergunta_Um = true;
        while(pergunta_Um) {
            System.out.println("\nQual seria a sequência correta?\n" + //
                    "1) Digitar a senha → localizar o painel → verificar o acesso.\n" + //
                    "2) Localizar o painel → digitar a senha → verificar o acesso → abrir a porta.\n" + //
                    "3) Abrir a porta → localizar o painel → digitar a senha.\n");

            System.out.print("Resposta: ");
            int resposta = sc.nextInt();
            sc.nextLine();

            if (resposta != 2) {
                ClearConsole.limpar();
                System.out.println("\nResposta incorreta! Tente novamente.\n");
                System.out.println("\nQual seria a sequência correta?\n" + //
                        "1) Digitar a senha → localizar o painel → verificar o acesso.\n" + //
                        "2) Localizar o painel → digitar a senha → verificar o acesso → abrir a porta.\n" + //
                        "3) Abrir a porta → localizar o painel → digitar a senha.\n");


            } else {
                System.out.println("\nMuito bem! Você acabou de organizar um algoritmo.\n" +
                        "Proxima pergunta!");
                pergunta_Um = false;
            }
            System.out.print("\n[Aperte" + negrito + " ENTER " + reset + "para continuar]");
            sc.nextLine();


            System.out.println();
            ClearConsole.limpar();

        }

        System.out.println("Pergunta 2 — O painel está aguardando!\n" + //
                negrito + "ENTRADA E SAÍDA DE DADOS" + reset);

        System.out.println(negrito + "\n\t[SISTEMA]" + reset);
        System.out.println("O painel está solicitando uma senha. Precisamos enviar uma informação para o sistema.\n");

        System.out.println(negrito + azul + "\n\t[NEXUS]");
        System.out.println("Orientação:" +
                "\nQuando o usuário digita uma informação para o programa, ele está fornecendo dados " +
                "que poderão ser utilizados pelo sistema. " +
                "Por exemplo, em Java, podemos utilizar o Scanner para receber informações digitadas." + reset);

        boolean pergunta_Dois = true;
        while(pergunta_Dois) {
            System.out.println("\nQuando Jin digita a senha no painel, o que está acontecendo?\n" + //
                    "1) O computador está recebendo uma informação.\n" + //
                    "2) O computador está exibindo uma informação.\n" + //
                    "3) O computador está apagando uma informação.\n");

            System.out.print("Resposta: ");
            int resposta = sc.nextInt();

            if (resposta != 1) {
                System.out.println("\nResposta incorreta! Tente novamente.\n");

            } else {
                System.out.println("\nExatamente! Isso é uma entrada de dados.\n" +
                        "Proxima pergunta!");
                pergunta_Dois = false;
            }

            System.out.print("\n[Aperte" + negrito + " ENTER " + reset + "para continuar]");
            sc.nextLine();

            System.out.println();
            ClearConsole.limpar();

        }

        System.out.println("Pergunta 3 — Seu primeiro comando!\n" + //
                negrito + "EXPERIÊNCIA PRÁTICA EM JAVA" + reset);

        System.out.println(negrito + "\n\t[SISTEMA]" + reset);
        System.out.println("A senha ainda não pode ser solicitada. Primeiro, precisamos exibir uma mensagem no painel.\n");

        System.out.println(negrito + azul + "\n\t[NEXUS]");
        System.out.println("Orientação:" +
                "\nSystem.out.print(); apresenta uma mensagem na tela. " +
                "As aspas delimitam o texto e o ponto e vírgula finaliza o comando. " + reset);

        //boolean pergunta_Tres = true;
        /*while(pergunta_Tres) {


        }*/

        System.out.print("\n[Aperte" + negrito + " ENTER " + reset + "para continuar]");
        sc.nextLine();


        System.out.println();
        ClearConsole.limpar();

        anim.animar(negrito + "\n\t[SISTEMA]" + reset);
        anim.animar(magenta + " Após a porta se destravar, Jin entra no laboratório." +
                "O local está empoeirado, com equipamentos espalhados e documentos esquecidos. Enquanto vasculha" +
                "as bancadas, encontra um notebook antigo ainda funcionando." + " Ao ligá-lo, " + negrito + azul + "Nexus " + reset + magenta + "identifica que aquele dispositivo" +
                "pode ser utilizado para armazenar informações e executar comandos.\n" + reset);

        System.out.println("""
                
               
                    _____________________
                   |  _________________  |
                   | |                 | |
                   | |                 | |
                   | |                 | |
                   | |_________________| |
                   |_____________________|
                  /  - - - - - - - - - -  \\
                 /  - - - - - - - - - - -  \\
                /          (_____)          \\
                |___________________________|
                
                """);
        System.out.println("Pergunta 3 — Objeto encontrado!\n" + //
                negrito + "VÁRIAVEIS" + reset);

        System.out.println(negrito + "\n\t[SISTEMA]" + reset);
        System.out.println("Este notebook pode armazenar informações. Mas precisamos entender como elas ficam guardadas.");
        System.out.println("Jin encontra um arquivo com o seguinte registro: ");
        System.out.println("nome = \"Kia\"\n");

        System.out.println(negrito + azul + "\n\t[NEXUS]");
        System.out.println("Orientação:" +
                "\nQuando o usuário digita uma informação para o programa, ele está fornecendo dados " +
                "qum valor, permitindo sua reutilização posterior no programa. " + reset);

        boolean pergunta_Quatro = true;
        while(pergunta_Quatro) {
            System.out.println("\nO que essa linha representa?\n" + //
                    "1) O sistema está criando uma variável chamada nome e guardando nela o texto \"Kia\"\n" + //
                    "2) O sistema está apagando o nome de Kia..\n" + //
                    "3) O sistema está abrindo um arquivo chamado \"nome\"..\n");

            System.out.print("Resposta: ");
            int resposta = sc.nextInt();

            if (resposta != 1) {
                System.out.println("\nResposta incorreta! Tente novamente.\n");

            } else {
                System.out.println("\nExatamente! Agora você sabe o que é uma váriavel.\n" +
                        "Proxima pergunta!");
                pergunta_Quatro = false;
            }

            System.out.println();
            ClearConsole.limpar();

        }

        System.out.println("Pergunta 4 — Desvendando Informações!\n" + //
                negrito + "TIPO DE DADOS" + reset);

        System.out.println(negrito + "\n\t[SISTEMA]" + reset);
        System.out.println("Este notebook pode armazenar informações. Mas precisamos entender como elas ficam guardadas.");
        System.out.println("Observe os registros encontrados no noteboo");
        System.out.println("nome = “Kia”  idade = 36 energia = 85.5 \n");

        System.out.println(negrito + azul + "\n\t[NEXUS]");
        System.out.println("Orientação:" +
                "\nCada valor manipulado pelo programa possui um tipo que define suas características e operações permitidas como `String` para sequências de " +
                "caracteres, `int` para números inteiros e `double` para valores com casas decimais \n" + reset);

        boolean pergunta_Cinco = true;
        while(pergunta_Cinco) {
            System.out.println("\nQual alternativa identifica corretamente os tipos de informação?\n" + //
                    "1) ''nome'' é String, ''idade'' é número int e ''energia'' é double.\n" + //
                    "2) Todas as informações são textos.\n" + //
                    "3) nome é texto, idade é número  e energia é número inteiro. \n");

            System.out.print("Resposta: ");
            int resposta = sc.nextInt();

            if (resposta != 1) {
                System.out.println("\nResposta incorreta! Tente novamente.\n");

            } else {
                System.out.println("\nExatamente! Isso você está entendendo o conceito de tipos de dados.\n" +
                        "Proxima pergunta!");
                pergunta_Cinco = false;
            }

            System.out.println(magenta + "Ao obter sucesso em acessar o notebook, Jin reflete." +
                    "Quem será Kia?");

            sc.nextLine();
            System.out.println();
            ClearConsole.limpar();

        }

        //boolean pergunta_Seis = true;
        /*while(pergunta_Seis) {


        }*/

        System.out.println(negrito + "\n\t[SISTEMA]" + reset);
        System.out.println(magenta + """ 
        Após retornar ao seu quarto, Jin conecta o notebook à rede de sua residência. O Nexus identifica uma brecha no sistema e 
        consegue acessar os controles eletrônicos da casa. Em um mundo dominado pela tecnologia, até mesmo tarefas simples, como acender uma lâmpada, dependem de sistemas automatizados. O quarto está completamente escuro. 
        Para continuar sua investigação, Jin precisa recuperar o controle da iluminação. O Nexus identifica que o sistema utiliza comandos digitais para indicar se a luz está ligada ou desligada. 
                        """ + reset);
        System.out.println("""
                
                 ______________________________________________________
                |                         |                           |\s
                |                         |                           |
                |                        / \\                          |
                |                       -----                         |
                |      ___________       /|\\         -----------      |
                |     |           |                  |         |      |
                |     |   AK'AI   |                  |         |      |
                |     |___________|                  |         |      |
                |                                    |         |      |
                |  |\\                                |      () |      |\s
                |  | \\                               |         |      |
                |  |  \\                              |         |      |
                |  |   |______________________       |         |      |
                |  |___|______________________|      |         |      |
                |  |                          |      |         |      |
                |__|__________________________|______|_________|______|
                
                """);
        System.out.println("Pergunta 5 — A luz está ligada?\n" + //
                negrito + "BOOLEAN" + reset);

        System.out.println(negrito + "\n\t[SISTEMA]" + reset);
        System.out.println("Agora, Jin terá que aprender a interpretar esses " +
                "estados e enviar o comando correto para acender a luz.");

        System.out.println(negrito + azul + "\n\t[NEXUS]");
        System.out.println("Orientação:" +
                "\nO sistema de iluminação utiliza dois estados: ligado ou desligado. " +
                "Na programação esses valores são utilizados com o tipo de dado boolean, que armazena apenas duas possibilidades e pode ser convertido implicitamente para um texto (\"false\" ou \"true\") ou um número (0 ou 1) pode ser usado para representar falso ou verdadeiro no tipo, onde for necessário.");

        boolean pergunta_Sete = true;
        while(pergunta_Sete) {
            System.out.println("\nEm programação, qual valor representa que a luz está ligada?\n" + //
                    "1) true\n" + //
                    "2) false\n" + //
                    "3) 0\n");

            System.out.print("Resposta: ");
            int resposta = sc.nextInt();

            if (resposta != 1) {
                System.out.println("\nResposta incorreta! Tente novamente.\n");

            } else {
                System.out.println("\nExatamente! Agora você sabe o conceito de booelean.\n" +
                        "Proxima pergunta!");
                pergunta_Sete = false;
            }

            System.out.println();
            ClearConsole.limpar();

        }

        System.out.println("Pergunta 6 — Verdadeiro ou Falso!\n" + //
                negrito + "BOOLEAN" + reset);

        System.out.println(negrito + "\n\t[SISTEMA]" + reset);
        System.out.println("O sistema registrou que a luz do quarto está desligada.");
        System.out.println("E retorno a seguinte informação: \n" + "boolean luz = false;");

        boolean pergunta_Oito = true;
        while(pergunta_Oito) {
            System.out.println("\nO que essa linha significa? \n" + //
                    "1) A luz está ligada.\n " + //
                    "2) A luz está desligada.\n" + //
                    "3) A luz está com defeito.  \n");

            System.out.print("Resposta: ");
            int resposta = sc.nextInt();

            if (resposta != 2) {
                System.out.println("\nResposta incorreta! Tente novamente.\n");

            } else {
                System.out.println("\nExatamente! Isso você está entendendo o conceito de boolean.\n" +
                        "Proxima pergunta!");
                pergunta_Oito = false;
            }

            System.out.println();
            ClearConsole.limpar();

        }

        System.out.println("Pergunta 7 — Vamos acender a luz!\n" + //
                negrito + "BOOLEAN" + reset);

        System.out.println(negrito + "\n\t[SISTEMA]" + reset);
        System.out.println("Agora precisamos alterar o estado da iluminação para que Jin consiga enxergar o ambiente.");
        System.out.println("Complete a linha de código para acender a luz do quarto: \n" +
                "boolean luz = ______");

        boolean pergunta_Nove = true;
        while(pergunta_Nove) {
            System.out.println("\nO que essa linha significa? \n" + //
                    "1) True.\n" + //
                    "2) Ligada\n" + //
                    "3) Acessa\n" + //
                    "4) False");

            System.out.print("Resposta: ");
            int resposta = sc.nextInt();

            if (resposta != 1) {
                System.out.println("\nResposta incorreta! Tente novamente.\n");
            } else {
                System.out.println("\nMuito bem! Para indicar que a luz está ligada, utilizamos true.\n");
                pergunta_Nove = false;
            }
        }
        men.mostrarMenu();
    }
}

