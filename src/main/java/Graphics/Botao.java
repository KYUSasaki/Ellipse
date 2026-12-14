package Graphics;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Botao implements ActionListener {

    // Classes //
    private final JButton jb;
    private Cliques cliques;

    public Botao(String text) {
        this.jb = new JButton(text);
        this.jb.addActionListener(this);
    }

    public void setDimension(int width, int height){
        jb.setPreferredSize(new Dimension(width, height));
        jb.setMinimumSize(new Dimension(width, height));
        jb.setMaximumSize(new Dimension(width, height));
    }

    // Função obrigatório de Action Listener //
    @Override
    public void actionPerformed(ActionEvent e) {
        if (cliques != null){
            try {
                cliques.run(e);
            } catch (Exception ex) {
                throw new RuntimeException(ex);
            }
        }
    }

    // Gets & Sets //

    public JButton getJb() {
        return jb;
    }
    public void setCliques(Cliques cliques){
        this.cliques = cliques;
    }
}
