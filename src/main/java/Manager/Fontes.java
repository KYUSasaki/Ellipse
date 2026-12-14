package Manager;

import java.awt.*;
import java.io.IOException;

public class Fontes {

    private final Font fonteBaumans = Font.createFont(Font.TRUETYPE_FONT, ClassLoader.getSystemResource("fonts/Baumans-Regular.ttf").openStream());
    private final Font fonteBeiruti = Font.createFont(Font.TRUETYPE_FONT, ClassLoader.getSystemResource("fonts/Beiruti-VariableFont_wght.ttf").openStream());

    public Fontes() throws IOException, FontFormatException {
    }

    public Font tamanhoFonte(Font fonte, int tamanho){
        return fonte.deriveFont((float) tamanho);
    }

    public Font getFonteBaumans() {
        return fonteBaumans;
    }

    public Font getFonteBeiruti() {
        return fonteBeiruti;
    }
}
