package Graphics;

import java.awt.*;

public class Caixa {

    // Classes //
    private final Checkbox cb;

    public Caixa(){
        cb = new Checkbox();
    }

    // Gets & Sets //

    public void setFocusable(boolean b){
        cb.setFocusable(b);
    }

    public Checkbox getCb() {
        return cb;
    }

}
