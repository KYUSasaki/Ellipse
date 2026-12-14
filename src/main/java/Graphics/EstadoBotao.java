package Graphics;

import javax.swing.*;

public class EstadoBotao {

    public EstadoBotao(){
    }

    public void mudarEstadoBotao(Botao botao, ImageIcon imageIcon, ImageIcon imageIcon2, ImageIcon imageIcon3){
        botao.getJb().setIcon(imageIcon);
        botao.getJb().setRolloverIcon(imageIcon2);
        botao.getJb().setPressedIcon(imageIcon3);
        botao.getJb().setBorderPainted(false);
    }
}
