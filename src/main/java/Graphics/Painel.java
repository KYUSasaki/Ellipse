package Graphics;

import javax.swing.*;
import java.awt.*;

public class Painel{

    // Classes //
    private final JPanel jp;
    private Color cor1;
    private Color cor2;

    public Painel(){
        this.jp = new JPanel();
    }

    // Função para definir a dimensão do painel //
    public void setDimension(int width, int height){
        this.jp.setPreferredSize(new Dimension(width, height));
        this.jp.setMaximumSize(new Dimension(width,height));
        this.jp.setMinimumSize(new Dimension(width, height));
    }

    public void setLayout(LayoutManager layout){
        jp.setLayout(layout);
    }

    // Gets & Sets //

    public JPanel getJp() {
        return jp;
    }
}
