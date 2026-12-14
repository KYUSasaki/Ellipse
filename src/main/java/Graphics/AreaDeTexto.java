package Graphics;

import javax.swing.*;
import java.awt.*;

public class AreaDeTexto {

    // Classes //
    private final JTextArea jta;
    private final JScrollPane sp;

    public AreaDeTexto(){
        this.jta = new JTextArea();
        this.sp = new JScrollPane(jta);
    }

    public void setBarraLateral(){
        sp.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
    }

    public void editavel(Boolean b){
        jta.setEditable(b);
    }

    // Gets & Sets //

    public JTextArea getJta() {
        return jta;
    }

    public JScrollPane getSp() {
        return sp;
    }
}
