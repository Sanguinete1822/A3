package pacotes;
public class ClearConsole {
    public static void limpar() {
        try {
            String sistemaOperacional = System.getProperty("os.name").toLowerCase();

            if (sistemaOperacional.contains("windows")) {
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else {
                new ProcessBuilder("clear").inheritIO().start().waitFor();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public static void limp_l(int linhas){
        for (int i =0; i <= linhas; i++){
            if (i == 0){
                System.out.print("\033[2K");
            } else{
                System.out.print("\033[1A");
                System.out.print("\033[2K");
            }

        }
    }
}