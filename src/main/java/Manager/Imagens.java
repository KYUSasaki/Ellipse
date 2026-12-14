package Manager;

import javax.swing.*;

public class Imagens {

    // Imagens //
    private final ImageIcon imagemIcone = new ImageIcon(ClassLoader.getSystemResource("img/Icone.png"));
    private final ImageIcon imagemDado = new ImageIcon(ClassLoader.getSystemResource("img/Dado.png"));

    public Imagens(){
    }

    // Gets & Sets //

    public ImageIcon getImagemIcone() {
        return imagemIcone;
    }

    public ImageIcon getImagemDado() {
        return imagemDado;
    }
}
