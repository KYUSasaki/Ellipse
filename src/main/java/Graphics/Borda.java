package Graphics;

import javax.swing.border.AbstractBorder;
import java.awt.*;

public class Borda extends AbstractBorder {

    private final int radius;
    private final Color corDaBorda;
    private final int grossuraBorda;

    public Borda(int radius, Color corDaBorda, int grossuraBorda) {
        this.radius = radius;
        this.corDaBorda = corDaBorda;
        this.grossuraBorda = grossuraBorda;
    }

    @Override
    public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
        Graphics2D g2 = (Graphics2D) g.create();

        // Suavização
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Cor e espessura
        g2.setColor(corDaBorda);
        g2.setStroke(new BasicStroke(grossuraBorda));

        // Ajuste para a espessura da borda
        int ajuste = grossuraBorda / 2;

        g2.drawRoundRect(
                x + ajuste,
                y + ajuste,
                width - grossuraBorda,
                height - grossuraBorda,
                radius,
                radius
        );

        g2.dispose();
    }

    @Override
    public Insets getBorderInsets(Component c) {
        int pad = grossuraBorda + 4;
        return new Insets(pad, pad, pad, pad); // Espaçamento interno balanceado
    }

    @Override
    public Insets getBorderInsets(Component c, Insets insets) {
        int pad = grossuraBorda + 4;
        insets.set(pad, pad, pad, pad);
        return insets;
    }
}