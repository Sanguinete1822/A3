package pacotes;
import static pacotes.Cores.*;
import static pacotes.BDD.*;
import static pacotes.ClearConsole.*;

import java.io.IOException;
import java.util.InputMismatchException;

public class Menu{
    public Menu(){
    }
    public void exibirMenu() throws IOException, InterruptedException {
            boolean menu_w = true;
            int menu;
            while (menu_w) {

                try {
                    System.out.println("===% MENU %===");
                    System.out.println("""
                            
                            [1] Novo Jogo
                            [2] Carregar Jogo
                            [3] Sair""");
                    System.out.print("\nEscolha: ");
                    menu = sc.nextInt();
                    sc.nextLine();

                } catch (InputMismatchException e) {
                    System.out.println("\nApenas números! digite novamente.\n");
                    sc.nextLine();
                    menu = 0;
                    continue;
                }

                switch (menu) {
                    case 1:
                        menu_w = false;
                        break;

                    case 2:
                        System.out.println("Em breve...");
                        System.exit(0);

                    case 3:
                        boolean menu_ = true;
                        while (menu_) {
                            int opcao;
                            try {
                                System.out.println(negrito + "\n$====$ || $====$\n" + reset);
                                System.out.println("Deseja realemente sair?");
                                System.out.println("[1] Não\n[2] Sim\n");
                                System.out.print("Escolha: ");
                                opcao = sc.nextInt();
                                System.out.println();
                            } catch (InputMismatchException e) {
                                System.out.println("\nApenas números! digite novamente.\n");
                                opcao = 0;
                                continue;
                            }

                            if (opcao == 2) {
                                System.out.println("Até mais!");
                                System.exit(0);

                            } else if (opcao == 1) {
                                System.out.println("Voltando ao menu...");
                                System.out.println();
                                menu_ = false;
                                ClearConsole.limpar();
                                break;
                            } else {
                                System.out.println("Opção inválida, digite novamente.");
                            }
                        }
                        break;
                    default:
                        System.out.println("\nOpção inválida, tente novamente.");
                        System.out.println();

                }
            }
    }
    public void mostrarMenu() throws InputMismatchException, IOException, InterruptedException {
        boolean menu_y = true;
        int menu = 0;
        int capitulos = 0;

        while (menu_y) {

            try {
                System.out.println("===% PAUSA %===");
                System.out.println("""
                        
                        [1] Continuar Jogo
                        [2] Consultar Nexus
                        [3] Voltar ao Menu Principal""");

                System.out.print("\nEscolha: ");
                menu = sc.nextInt();
                sc.nextLine();

            } catch (InputMismatchException e) {
                System.out.println("\nOpção inválida, digite novamente.\n");
                sc.nextLine();
            }
            switch (menu) {
                case 1:
                    System.out.println("Voltando ao jogo...");
                    menu_y = false;
                    break;

                case 2:
                    while (true) {
                        System.out.println(negrito + "\n$====$ || $====$\n" + reset);
                        Dicionario.exibirComandos();
                        System.out.print("\nEscolha: ");
                        capitulos = sc.nextInt();
                        sc.nextLine();
                    }
                case 3:
                    ClearConsole.limpar();
                    new Menu().exibirMenu();
                default:
                    break;
            }
        }
    }
}
