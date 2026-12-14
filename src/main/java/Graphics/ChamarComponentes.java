package Graphics;

import javax.swing.*;
import java.awt.*;

public class ChamarComponentes {

    private final GridBagConstraints c = new GridBagConstraints(); // Possibilita que consigamos adicionar valores para realocar o componentes.

    public ChamarComponentes(){
    }

    public Janela chamarJanela(String text, LayoutManager manager, int width, int height){
        Janela janela = new Janela(text);                     // Cria a janela solicitando um título.
        janela.setUndecorated();                              // Faz com que a janela não tenha os botões padrões de fechamento, minimização e redimensionamento.
        janela.setMinimumSize(width,height);
        janela.setDefaultCloseOperation(janela.getFECHAR());  // Faz com que quando a janela for fechada não a faça continuar ativa em segundo plano.
        janela.setLayout(manager);                            // Solicita que um layout para a janela seja definido.
        return janela;
    }

    public Painel chamarPainel(Janela janela, LayoutManager layoutManager, int width, int height, int gridWidth, int gridHeight, int gbcx, int gbcy, int instop, int insleft, int insbot, int insright){
        Painel painel = new Painel();                              // Cria um painel em uma janela.
        painel.setDimension(width, height);                        // Solicita uma dimensão horizontal e vertical do painel.
        c.insets = new Insets(instop, insleft, insbot, insright);  // Utiliza o GridBagLayout para que consigamos a partir dos insets, definir o posicionamento do componente.
        c.gridwidth = gridWidth;                                   // Solicita quantos outros componentes abaixo deste devem ser cobertos horizontalmente.
        c.gridheight = gridHeight;                                 // Solicita quantos outros componentes abaixo deste devem ser cobertos verticalmente.
        c.gridx = gbcx;                                            // Solicita o posicionamento horizontal deste componente.
        c.gridy = gbcy;                                            // Solicita o posicionamento vertical deste componente.
        painel.setLayout(layoutManager);                           // Solicita que um layout para a janela seja definido.
        janela.getjFrame().add(painel.getJp(), c);                 // Atribui as configurações de posicionamento ao componente enquanto o adiciona a janela criada.
        return painel;
    }

    public PainelGradiente chamarPainelGradiente(Janela janela, Color corInicial, Color corFinal, int width, int height, int gridWidth, int gridHeight, int gbcx, int gbcy, int instop, int insleft, int insbot, int insright){
        PainelGradiente painelGradiente = new PainelGradiente();
        painelGradiente.definirCores(corInicial, corFinal);
        Dimension dimension = new Dimension(width, height);
        painelGradiente.setPreferredSize(dimension); // ESSENCIAL
        painelGradiente.setMinimumSize(dimension);
        c.insets = new Insets(instop, insleft, insbot, insright);
        c.gridwidth = gridWidth;
        c.gridheight = gridHeight;
        c.gridx = gbcx;
        c.gridy = gbcy;
        janela.getjFrame().add(painelGradiente, c);
        return painelGradiente;
    }

    public Botao chamarBotao(Painel painel, String text, int width, int height, int gridWidth, int gridHeight, int gbcx, int gbcy, int instop, int insleft, int insbot, int insright){
        Botao botao = new Botao(text);
        botao.setDimension(width, height);
        c.insets = new Insets(instop, insleft, insbot, insright);
        c.gridwidth = gridWidth;
        c.gridheight = gridHeight;
        c.gridx = gbcx;
        c.gridy = gbcy;
        painel.getJp().add(botao.getJb(), c);
        return botao;
    }

    public BotaoComBorda chamarBotaoComBorda(Painel painel, String text, int width, int height, int gridWidth, int gridHeight, int gbcx, int gbcy, int instop, int insleft, int insbot, int insright){
        BotaoComBorda botaoComBorda = new BotaoComBorda(text);
        botaoComBorda.setDimension(width, height);
        c.insets = new Insets(instop, insleft, insbot, insright);
        c.gridwidth = gridWidth;
        c.gridheight = gridHeight;
        c.gridx = gbcx;
        c.gridy = gbcy;
        painel.getJp().add(botaoComBorda, c);
        return botaoComBorda;
    }

    @SuppressWarnings("rawtypes")
    public Selecao chamarSelecao(Painel painel, int width, int height, int gridWidth, int gridHeight, int gbcx, int gbcy, int instop, int insleft, int insbot, int insright){
        Selecao selecao = new Selecao();
        selecao.setDimension(width, height);
        selecao.setSelectionItem(null);
        c.insets = new Insets(instop, insleft, insbot, insright);
        c.gridwidth = gridWidth;
        c.gridheight = gridHeight;
        c.gridx = gbcx;
        c.gridy = gbcy;
        painel.getJp().add(selecao.getJComboBox(), c);
        return selecao;
    }

    public CaixaDeTexto chamarCaixaDeTexto(Painel painel, int width, int height, int gridWidth, int gridHeight, int gbcx, int gbcy, int instop, int insleft, int insbot, int insright){
        CaixaDeTexto caixaDeTexto = new CaixaDeTexto();
        caixaDeTexto.setDimension(width, height);
        c.insets = new Insets(instop, insleft, insbot, insright);
        c.gridwidth = gridWidth;
        c.gridheight = gridHeight;
        c.gridx = gbcx;
        c.gridy = gbcy;
        painel.getJp().add(caixaDeTexto.getJt(), c);
        return caixaDeTexto;
    }

    public CaixaDeSenha chamarCaixaDeSenha(Painel painel, int width, int height, int gridWidth, int gridHeight, int gbcx, int gbcy, int instop, int insleft, int insbot, int insright){
        CaixaDeSenha caixaDeSenha = new CaixaDeSenha();
        caixaDeSenha.setDimension(width, height);
        c.insets = new Insets(instop, insleft, insbot, insright);
        c.gridwidth = gridWidth;
        c.gridheight = gridHeight;
        c.gridx = gbcx;
        c.gridy = gbcy;
        painel.getJp().add(caixaDeSenha.getJpf(), c);
        return caixaDeSenha;
    }

    public Caixa chamarCaixa(Painel painel, boolean b, int gridWidth, int gridHeight,int gbcx, int gbcy, int instop, int insleft, int insbot, int insright){
        Caixa caixa = new Caixa();
        caixa.setFocusable(b); // Solicita que decidamos se a caixa deve estar focada, faz com que possa ser utilizada sem que o usuário clique com o mouse na caixa.
        c.insets = new Insets(instop, insleft, insbot, insright);
        c.gridwidth = gridWidth;
        c.gridheight = gridHeight;
        c.gridx = gbcx;
        c.gridy = gbcy;
        painel.getJp().add(caixa.getCb(), c);
        return caixa;
    }

    public Texto chamarTexto(Painel painel, String string, ImageIcon imageIcon, Color color, int gridWidth, int gridHeight,int gbcx, int gbcy, int instop, int insleft, int insbot, int insright){
        Texto texto = new Texto(string);
        texto.setIcon(imageIcon); // Solicita que definamos uma imagem ao texto.
        texto.setColor(color);    // Solicita que definamos uma cor ao texto.
        c.insets = new Insets(instop, insleft, insbot, insright);
        c.gridwidth = gridWidth;
        c.gridheight = gridHeight;
        c.gridx = gbcx;
        c.gridy = gbcy;
        painel.getJp().add(texto.getJl(), c);
        return texto;
    }

    public Texto chamarTextoEmPainelGradiente(PainelGradiente painel, String string, ImageIcon imageIcon, Color color, int gridWidth, int gridHeight,int gbcx, int gbcy, int instop, int insleft, int insbot, int insright){
        Texto texto = new Texto(string);
        texto.setIcon(imageIcon); // Solicita que definamos uma imagem ao texto.
        texto.setColor(color);    // Solicita que definamos uma cor ao texto.
        c.insets = new Insets(instop, insleft, insbot, insright);
        c.gridwidth = gridWidth;
        c.gridheight = gridHeight;
        c.gridx = gbcx;
        c.gridy = gbcy;
        painel.add(texto.getJl(), c);
        return texto;
    }

    public TextoComSombra chamarTextoComSombra(Painel painel, String string, ImageIcon imageIcon, int gridWidth, int gridHeight,int gbcx, int gbcy, int instop, int insleft, int insbot, int insright){
        TextoComSombra texto = new TextoComSombra(string);
        texto.setIcon(imageIcon); // Solicita que definamos uma imagem ao texto.
        c.insets = new Insets(instop, insleft, insbot, insright);
        c.gridwidth = gridWidth;
        c.gridheight = gridHeight;
        c.gridx = gbcx;
        c.gridy = gbcy;
        painel.getJp().add(texto, c);
        return texto;
    }

    public TextoComSombra chamarTextoComSombraEmPainelGradiente(PainelGradiente painel, String string, ImageIcon imageIcon, int gridWidth, int gridHeight,int gbcx, int gbcy, int instop, int insleft, int insbot, int insright){
        TextoComSombra texto = new TextoComSombra(string);
        texto.setIcon(imageIcon); // Solicita que definamos uma imagem ao texto.
        c.insets = new Insets(instop, insleft, insbot, insright);
        c.gridwidth = gridWidth;
        c.gridheight = gridHeight;
        c.gridx = gbcx;
        c.gridy = gbcy;
        painel.add(texto, c);
        return texto;
    }

    public AreaDeTexto chamarAreaDeTexto(Painel painel, int width, int height, int gridWidth, int gridHeight, int gbcx, int gbcy, int instop, int insleft, int insbot, int insright){
        AreaDeTexto areaDeTexto = new AreaDeTexto();
        areaDeTexto.getSp().setPreferredSize(new Dimension(width, height));
        c.insets = new Insets(instop, insleft, insbot, insright);
        c.gridwidth = gridWidth;
        c.gridheight = gridHeight;
        c.gridx = gbcx;
        c.gridy = gbcy;
        areaDeTexto.setBarraLateral();
        painel.getJp().add(areaDeTexto.getSp(), c);
        return areaDeTexto;
    }

    public BarraDeCarregamento chamarBarraDeCarregamento(Painel painel, int width, int height, int gridWidth, int gridHeight, int gbcx, int gbcy, int instop, int insleft, int insbot, int insright, int valorInicial, int valorFinal, boolean carregamentoContinuo, String textoDentroDaBarra){
        BarraDeCarregamento barraDeCarregamento = new BarraDeCarregamento(valorInicial, valorFinal);
        barraDeCarregamento.tamanhoDaBarra(width, height);
        c.insets = new Insets(instop, insleft, insbot, insright);
        c.gridwidth = gridWidth;
        c.gridheight = gridHeight;
        c.gridx = gbcx;
        c.gridy = gbcy;
        barraDeCarregamento.carregamentoContinuo(carregamentoContinuo);
        barraDeCarregamento.textoDentroBarra(textoDentroDaBarra);
        painel.getJp().add(barraDeCarregamento.getjProgressBar(), c);
        return barraDeCarregamento;
    }

    public Scroll chamarScroll(Janela janela, Component component, Color corDaBarra, int width, int height, int gridWidth, int gridHeight, int gbcx, int gbcy, int instop, int insleft, int insbot, int insright){
        Scroll scroll = new Scroll(component, corDaBarra);
        scroll.setDimension(width, height);
        scroll.retirarFundoBarra();
        c.insets = new Insets(instop, insleft, insbot, insright);
        c.gridwidth = gridWidth;
        c.gridheight = gridHeight;
        c.gridx = gbcx;
        c.gridy = gbcy;
        c.fill = GridBagConstraints.BOTH;
        janela.getjFrame().add(scroll.getjScrollPane(),c);
        return scroll;
    }
}
