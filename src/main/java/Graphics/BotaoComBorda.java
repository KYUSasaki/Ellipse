package Graphics;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.geom.RoundRectangle2D;

public class BotaoComBorda extends JButton implements ActionListener {

    private Cliques cliques;
    private int arc = 40; // raio da borda arredondada

    public BotaoComBorda(String text) {
        super(text);
        addActionListener(this);
        setContentAreaFilled(false);
        setFocusPainted(false);
        setOpaque(false); // Permite transparência nos cantos
    }

    public void setDimension(int width, int height){
        setPreferredSize(new Dimension(width, height));
        setMinimumSize(new Dimension(width, height));
        setMaximumSize(new Dimension(width, height));
    }

    public void setArredondamento(int arc) {
        this.arc = arc;
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();

        // Suavização
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Forma arredondada
        Shape forma = new RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), arc, arc);

        // Pinta o fundo com a cor do botão
        g2.setColor(getBackground());
        g2.fill(forma);

        // Define o recorte para limitar tudo dentro do formato
        g2.setClip(forma);

        // Pinta o texto (sem fundo padrão, pois já pintamos o fundo antes)
        super.paintComponent(g2);

        g2.dispose();
    }


    // Listener de ação //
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

    public void setCliques(Cliques cliques){
        this.cliques = cliques;
    }
}
