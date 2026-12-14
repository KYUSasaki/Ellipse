package Graphics;

import javax.swing.*;
import java.awt.*;

@SuppressWarnings({"rawtypes", "unchecked"})
public class Selecao <E> {

    // Classes //
    private final JComboBox jc;

    public Selecao(){
        this.jc = new JComboBox();
    }

    public void setDimension(int width, int height){
        this.jc.setPreferredSize(new Dimension(width, height));
        this.jc.setMaximumSize(new Dimension(width, height));
        this.jc.setMinimumSize(new Dimension(width, height));
    }

    // Gets & Sets //

    public void addItem(E item){
        jc.addItem(item);
    }

    public void setSelectionItem(Object object){
        jc.setSelectedItem(object);
    }

    public JComboBox<E> getJComboBox(){
        return jc;
    }
}
