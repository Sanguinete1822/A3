package pacotes;


import org.jline.terminal.Attributes;
import org.jline.terminal.Terminal;
import org.jline.terminal.TerminalBuilder;
import org.jline.utils.NonBlockingReader;
import pacotes.Menu;
import java.io.IOException;

public class Pause {

    public Terminal terminal;
    public NonBlockingReader leitor;

    public Pause() throws IOException {
        terminal = TerminalBuilder.terminal();

        System.out.println("Nome: " + terminal.getName());
        System.out.println("Tipo: " + terminal.getType());

        leitor = terminal.reader();
        escuta();
    }

    void escuta() throws IOException {
        Attributes original = terminal.enterRawMode();
            lendo();
    }

    void lendo() throws IOException {
        while (true) {
            int tecla = leitor.read();
            if (tecla == 27){
                new Menu("Menu").exibirMenu();
            }
        }
    }
}