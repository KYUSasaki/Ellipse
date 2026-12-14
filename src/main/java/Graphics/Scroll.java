package Graphics;

import javax.swing.*;
import javax.swing.plaf.basic.BasicScrollBarUI;
import java.awt.*;

public class Scroll extends BasicScrollBarUI {
    // Classes //
    private final JScrollPane jScrollPane;
    private final JScrollBar jScrollBar;

    public Scroll(Component component, Color thumbColor) {
        this.jScrollPane = new JScrollPane(component);
        this.thumbColor = thumbColor;
        this.jScrollBar = jScrollPane.getVerticalScrollBar();
        jScrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
    }

    public void setDimension(int width, int height){
        this.jScrollPane.setMinimumSize(new Dimension(width, height));
        this.jScrollPane.setMaximumSize(new Dimension(width, height));
        this.jScrollPane.setPreferredSize(new Dimension(width, height));
    }

    public void retirarBarraVertical(){
        jScrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_NEVER);
    }

    public void retirarBarraHorizontal(){
       jScrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
    }

    public void retirarFundoBarra(){
        jScrollPane.setOpaque(false);
        jScrollPane.getViewport().setOpaque(false);
    }

    public static void customizarScrollBar(JScrollBar scrollBar, Color corThumb) {
        scrollBar.setUI(new BasicScrollBarUI() {
            @Override
            protected void paintTrack(Graphics g, JComponent c, Rectangle trackBounds) {
            }

            @Override
            protected void paintThumb(Graphics g, JComponent c, Rectangle thumbBounds) {
                if (thumbBounds.isEmpty() || !scrollBar.isEnabled()) {
                    return;
                }

                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                g2.setPaint(corThumb);

                int arc = 10;
                g2.fillRoundRect(thumbBounds.x, thumbBounds.y,
                        thumbBounds.width, thumbBounds.height, arc, arc);

                g2.dispose();
            }

            @Override
            protected JButton createDecreaseButton(int orientation) {
                return createZeroButton();
            }

            @Override
            protected JButton createIncreaseButton(int orientation) {
                return createZeroButton();
            }

            private JButton createZeroButton() {
                JButton button = new JButton();
                button.setPreferredSize(new Dimension(0, 0));
                button.setMinimumSize(new Dimension(0, 0));
                button.setMaximumSize(new Dimension(0, 0));
                return button;
            }
        });

        if (scrollBar.getOrientation() == JScrollBar.VERTICAL) {
            scrollBar.setPreferredSize(new Dimension(10, Integer.MAX_VALUE));
        } else {
            scrollBar.setPreferredSize(new Dimension(Integer.MAX_VALUE, 10));
        }
        scrollBar.setOpaque(false);
    }

    // Gets & Sets //
    public JScrollPane getjScrollPane() {
        return jScrollPane;
    }

    public JScrollBar getjScrollBar() {
        return jScrollBar;
    }
}
