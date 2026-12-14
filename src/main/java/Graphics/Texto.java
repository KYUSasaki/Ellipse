package Graphics;

import javax.swing.*;
import java.awt.*;

@SuppressWarnings("MagicConstant")
public class Texto {

    // Classes //
    private final JLabel jl;

    public Texto(String string){
        jl = new JLabel(string);
    }

    // Função para definir uma ImageIcon para o texto //
    public void setIcon(ImageIcon imageIcon){
        jl.setIcon(imageIcon);
    }

    // Função para definir cor do texto //
    public void setColor(Color color){
        jl.setForeground(color);
    }

    // Função para definir fonte do texto //
    public void setFont(String fonte, int tipo, int size){
        Font f = new Font(fonte, tipo, size);
        jl.setFont(f);
    }

    // Gets & Sets //

    public JLabel getJl() {
        return jl;
    }
}
