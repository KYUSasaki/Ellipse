package Graphics;

import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.awt.image.ConvolveOp;
import java.awt.image.Kernel;

public class TextoComSombra extends JLabel{

    public TextoComSombra(String string){
        super(string);
        setOpaque(false);
    }

    @Override
    protected void paintComponent(Graphics g) {
        String texto = getText();
        Font fonte = getFont();
        Color corTexto = getForeground();
        Color corSombra = new Color(0, 0, 0, 100); // preto translúcido

        Graphics2D g2 = (Graphics2D) g.create();
        g2.setFont(fonte);
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        FontMetrics fm = g2.getFontMetrics();
        int x = 5;
        int y = getHeight() / 2 + fm.getAscent() / 2;

        // Cria imagem para sombra
        BufferedImage sombraImg = new BufferedImage(getWidth(), getHeight(), BufferedImage.TYPE_INT_ARGB);
        Graphics2D gSombra = sombraImg.createGraphics();
        gSombra.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        gSombra.setFont(fonte);
        gSombra.setColor(corSombra);
        gSombra.drawString(texto, x + 3, y + 3); // deslocamento da sombra
        gSombra.dispose();

        // Aplica blur
        sombraImg = aplicarBlur(sombraImg);

        // Desenha sombra
        g2.drawImage(sombraImg, 0, 0, null);

        // Desenha texto principal
        g2.setColor(corTexto);
        g2.drawString(texto, x, y);

        g2.dispose();
    }

    private BufferedImage aplicarBlur(BufferedImage img) {
        float[] kernel = {
                1f / 16, 2f / 16, 1f / 16,
                2f / 16, 4f / 16, 2f / 16,
                1f / 16, 2f / 16, 1f / 16
        };
        ConvolveOp op = new ConvolveOp(new Kernel(3, 3, kernel), ConvolveOp.EDGE_NO_OP, null);
        return op.filter(img, null);
    }

    @Override
    public Dimension getPreferredSize() {
        FontMetrics fm = getFontMetrics(getFont());
        int width = fm.stringWidth(getText()) + 20;
        int height = fm.getHeight() + 20;
        return new Dimension(width, height);
    }
}
