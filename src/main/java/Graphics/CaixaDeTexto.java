package Graphics;

import javax.swing.*;
import java.awt.*;

public class CaixaDeTexto {

    // Classes //
    private final JTextField jt;

    public CaixaDeTexto(){
        this.jt = new JTextField();
    }

    public void setDimension(int width, int height){
        this.jt.setPreferredSize(new Dimension(width, height));
        this.jt.setMaximumSize(new Dimension(width, height));
        this.jt.setMinimumSize(new Dimension(width, height));
    }

    public void setTextoFundo(String textoFundo){
        this.jt.addFocusListener(new java.awt.event.FocusAdapter() {
            @Override
            public void focusGained(java.awt.event.FocusEvent event){
                if (jt.getText().equals(textoFundo)){
                    jt.setText("");
                    jt.setForeground(Color.black);
                }
            }

            public void focusLost(java.awt.event.FocusEvent event){
                if (jt.getText().isEmpty()) {
                    jt.setForeground(Color.decode("#0B053D"));
                    jt.setText(textoFundo);
                }
            }
        });
    }

    // Gets & Sets //

    public JTextField getJt() {
        return jt;
    }
}
