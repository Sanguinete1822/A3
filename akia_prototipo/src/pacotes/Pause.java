package pacotes;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.*;
public class Pause implements KeyListener {
    int tecla;
    public Pause(){

    }
    @Override
    public void keyTyped(KeyEvent e) {

    }

    @Override
    public void keyPressed(KeyEvent e) {
        tecla = e.getKeyCode();
    }

    @Override
    public void keyReleased(KeyEvent e) {

    }
    public void exibir(){
        System.out.println(tecla);
    }
}
