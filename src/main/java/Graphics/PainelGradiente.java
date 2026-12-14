package Graphics;

import javax.swing.*;
import java.awt.*;

public class PainelGradiente extends JPanel {

    private Color corInicial;
    private Color corFinal;

    public PainelGradiente(){
    }

    public void definirCores(Color corInicial, Color corFinal){
        this.corInicial = corInicial;
        this.corFinal = corFinal;
    }

    @Override
    public void paintComponent(Graphics graphics){
        super.paintComponent(graphics);
        Graphics2D graphics2D = (Graphics2D) graphics.create();
        GradientPaint gradientPaint = new GradientPaint(0,0,corInicial, getWidth(),0, corFinal);
        graphics2D.setPaint(gradientPaint);
        graphics2D.fillRect(0,0,getWidth(), getHeight());
    }

}
