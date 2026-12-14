package Graphics;

import java.awt.*;

public class BarraDeCarregamento {
    private final BarraPersonalizada jProgressBar;

    public BarraDeCarregamento(int valorInicial, int valorFinal){
        this.jProgressBar = new BarraPersonalizada(valorInicial, valorFinal, 13);
    }

    public void tamanhoDaBarra(int width, int height){
        this.jProgressBar.setPreferredSize(new Dimension(width, height));
    }

    public void carregamentoContinuo(boolean b){
        this.jProgressBar.setIndeterminate(b);
    }

    public void textoDentroBarra(String texto){
        this.jProgressBar.setString(texto);
        this.jProgressBar.setStringPainted(true);
    }

    public void porcentagemAtualBarra(int valor){
        this.jProgressBar.setValue(valor);
    }

    public BarraPersonalizada getjProgressBar() {
        return jProgressBar;
    }
}
