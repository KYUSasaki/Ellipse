package Graphics;

import javax.swing.*;
import java.awt.*;

public class BarraPersonalizada extends JProgressBar {
    private final int radius;

    public BarraPersonalizada(int min, int max, int radius) {
        super(min, max);
        this.radius = radius;

        setOpaque(false);                // Fundo transparente
        setBorderPainted(false);         // Remove borda padrão
        setForeground(new Color(60, 60, 255, 180)); // Cor do preenchimento
        setBackground(new Color(255, 255, 255, 50)); // Fundo levemente translúcido
        setStringPainted(true);
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();

        // Suavização
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Fundo arredondado
        g2.setColor(getBackground());
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), radius, radius);

        // Barra de progresso
        int fillWidth = (int) (getPercentComplete() * getWidth());
        g2.setColor(getForeground());
        g2.fillRoundRect(0, 0, fillWidth, getHeight(), radius, radius);

        // Desenha o texto se necessário
        super.paintBorder(g2); // para o texto
        g2.dispose();
    }
}
