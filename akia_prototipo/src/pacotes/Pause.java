
package pacotes;

import org.jline.terminal.*;
import java.io.IOException;

public class Pause {

    static Terminal terminal;
    static Attributes original;
    static volatile boolean executando;
    static Thread thread;

    public static void escutando() throws IOException {

        if (terminal == null)
            terminal = TerminalBuilder.terminal();

        original = terminal.enterRawMode();
        executando = true;

        thread = new Thread(() -> {
            boolean esc = false;

            try {
                while (executando) {
                    int tecla = terminal.reader().read(100);

                    if (tecla == 27) {
                        esc = true;
                        executando = false;
                        break;
                    }
                }
            } catch (IOException e) {
                e.printStackTrace();
            } finally {
                terminal.setAttributes(original);
                original = null;
            }

            if (esc) {
                try {
                    new Menu().mostrarMenu();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        });

        thread.start();
    }

    public static void fechar() throws InterruptedException {

        executando = false;

        if (thread != null) {
            thread.join();
            thread = null;
        }

        if (original != null) {
            terminal.setAttributes(original);
            original = null;
        }
    }
}
