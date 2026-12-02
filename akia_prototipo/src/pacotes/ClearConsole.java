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
}