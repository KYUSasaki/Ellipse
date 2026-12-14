package Pages;

import Manager.GerenciarClasses;
import Graphics.Janela;

import java.awt.*;

public class CriarJanela {

    // Classes //
    private final GerenciarClasses gerenciarClasses;
    private Janela janela;

    public CriarJanela(GerenciarClasses gerenciarClasses){
        this.gerenciarClasses = gerenciarClasses;
    }

    public void mostrarJanela(){
        janela = gerenciarClasses.getChamarComponentes().chamarJanela("Ellipse", new GridBagLayout(),0, 0);
        janela.getjFrame().getContentPane().setBackground(Color.decode(gerenciarClasses.getPaginaLogin().ROXO_CLARO));
    }

    public void modificarJanela(){
        janela.setMinimumSize(gerenciarClasses.getDefinirTamanhoComponentes().getTamanhoLarguraTelaAcesso(),
                gerenciarClasses.getDefinirTamanhoComponentes().getTamanhoAlturaTelaAcesso());
//        System.out.println("Janela: " + gerenciarClasses.getDefinirTamanhoComponentes().getTamanhoLarguraTelaAcesso() + " | " +
//                gerenciarClasses.getDefinirTamanhoComponentes().getTamanhoAlturaTelaAcesso());
        janela.setCenter();
        janela.getjFrame().setIconImage(gerenciarClasses.getImagens().getImagemIcone().getImage());
    }

    // Gets & Sets //

    public Janela getJanela() {
        return janela;
    }
}
