package Graphics;

import javax.swing.*;
import java.awt.*;

@SuppressWarnings("MagicConstant")
public class Janela {

    // Classes //
    private final JFrame jf;

    // Funções para serem usadas pela classe "ChamarComponentes" //
    public Janela(String text){
        this.jf = new JFrame(text);
    }

    // Define o tamanho da janela //
    public void setExtendedState(int tamanho){
        this.jf.setExtendedState(tamanho);
    }

    // Faz com que a janela não tenha os botões padrões de fechamento, minimização e redimensionamento //
    public void setUndecorated(){
        this.jf.setUndecorated(true);
    }

    // Função para que ao fechar janela um tipo de comportamento seja seguido //
    public void setDefaultCloseOperation(int fechar){
        this.jf.setDefaultCloseOperation(fechar);
    }

    public void setMinimumSize(int width, int height){
        this.jf.setMinimumSize(new Dimension(width, height));
    }

    public void setCenter(){
        this.jf.setLocationRelativeTo(null);
    }

    // Função para definir se a janela estará visível ou não //
    public void setVisible(){
        this.jf.setVisible(true);
    }

    // Função para definir o layout da Janela //
    public void setLayout(LayoutManager manager){
        this.jf.setLayout(manager);
    }

    // Função para pegar o tamanho vertical da tela criada //
    public int getVerticalSize(){
        Toolkit t = Toolkit.getDefaultToolkit();
        Dimension d = t.getScreenSize();
        return d.height;
    }

    // Função para pegar o tamanho horizontal da tela criada //
    public int getHorizontalSize(){
        Toolkit t = Toolkit.getDefaultToolkit();
        Dimension d = t.getScreenSize();
        return d.width;
    }

    // Gets & Sets //

    public JFrame getjFrame() {
        return jf;
    }

    public int getTELA_CHEIA() {
        // Valores padrões de JFrame //
        // Define um valor para que a janela ocupe o espaço da tela por completo.
        return JFrame.MAXIMIZED_BOTH;
    }

    public int getFECHAR() {
        // Define um valor para que quando a janela for fechada não a faça continuar ativa em segundo plano.
        return JFrame.EXIT_ON_CLOSE;
    }


}
