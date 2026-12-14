package Graphics;

import javax.swing.*;
import java.awt.*;
import Graphics.CaixaDeTexto;
import Manager.GerenciarClasses;

public class CaixaDeSenha {

    // Classes //
    private final JPasswordField jpf;

    public CaixaDeSenha(){
        this.jpf = new JPasswordField();
    }

    public void setDimension(int width, int height){
        this.jpf.setPreferredSize(new Dimension(width, height));
        this.jpf.setMaximumSize(new Dimension(width, height));
        this.jpf.setMinimumSize(new Dimension(width, height));
    }

    public void setEchoChar(char c){
        this.jpf.setEchoChar(c);
    }

    // Gets & Sets //

    public JTextField getJpf() {
        return jpf;
    }
}
