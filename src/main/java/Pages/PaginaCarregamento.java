package Pages;

import Graphics.*;
import Manager.DefinirTamanhoComponentes;
import Manager.GerenciarClasses;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class PaginaCarregamento {
    private final GerenciarClasses gerenciarClasses;
    private DefinirTamanhoComponentes definirTamanhoComponentes;

    private Janela janela;

    private Painel painelCarregamento;

    private BarraDeCarregamento carregamento;

    private TextoComSombra tituloEllipse;

    private int duracao = 200;
    private int tempoDeAtualizacao = 7;
    private int passos = duracao / tempoDeAtualizacao;
    private int contador = 0;
    private Timer timerAtual;

    public PaginaCarregamento(GerenciarClasses gerenciarClasses){
        this.gerenciarClasses = gerenciarClasses;
    }

    public void criarPagina(){
        janela = gerenciarClasses.getCriarJanela().getJanela();
        definirTamanhoComponentes = gerenciarClasses.getDefinirTamanhoComponentes();
    }

    public void criarPainel(int larguraPainel, int alturaPainel){
        painelCarregamento = gerenciarClasses.getChamarComponentes().chamarPainel(janela, new GridBagLayout(), larguraPainel, alturaPainel,
                0,0,0,0,0,0,0,0);
        painelCarregamento.getJp().setBackground(Color.decode(gerenciarClasses.getPaginaLogin().ROXO_CLARO));
    }

    public void carregamento(){
        tituloEllipse = gerenciarClasses.getChamarComponentes().chamarTextoComSombra(painelCarregamento, "Ellipse", null,
                0,1,0, 0,0,0,10,0);
        tituloEllipse.setFont(gerenciarClasses.getFontes().tamanhoFonte(gerenciarClasses.getFontes().getFonteBaumans(),
                definirTamanhoComponentes.calcularTamanhoFonteTitulo(definirTamanhoComponentes.getTamanhoLarguraTelaAcesso(),
                        definirTamanhoComponentes.getTamanhoAlturaCabecalhoAcesso())));
        tituloEllipse.setForeground(Color.decode(gerenciarClasses.getPaginaLogin().BRANCO));

        contador = 0;

        carregamento = gerenciarClasses.getChamarComponentes().chamarBarraDeCarregamento(painelCarregamento,
                definirTamanhoComponentes.getTamanhoLarguraTelaCadastro() - (int)(definirTamanhoComponentes.getTamanhoLarguraTelaCadastro() * 0.7117437722419929),
                13, 0, 0, 0, 1, 0, 0, 10, 0, contador, passos, false,
                "");
        carregamento.getjProgressBar().setForeground(Color.decode(gerenciarClasses.getPaginaLogin().ROXO_MEDIO));
//        painelCarregamento.getJp().setBorder(new EmptyBorder(0,0,definirTamanhoComponentes.getTamanhoAlturaPainelTituloCadastro(),0));
    }

    public void redimensionarTela(Runnable executarAcao) {
        Dimension tamanhoInicial = janela.getjFrame().getSize();
        int larguraFinal;
        int alturaFinal;

        if (gerenciarClasses.getPaginaLogin().isAcessouConta()){
            larguraFinal = definirTamanhoComponentes.getTamanhoLarguraTelaTotal();
            alturaFinal = definirTamanhoComponentes.getTamanhoAlturaTelaTotal();
        } else if(tamanhoInicial.width == definirTamanhoComponentes.getTamanhoLarguraTelaAcesso()){
            larguraFinal = definirTamanhoComponentes.getTamanhoLarguraTelaCadastro();
            alturaFinal = definirTamanhoComponentes.getTamanhoAlturaTelaCadastro();
        } else if (tamanhoInicial.width == definirTamanhoComponentes.getTamanhoLarguraTelaCadastro()) {
            larguraFinal = definirTamanhoComponentes.getTamanhoLarguraTelaAcesso();
            alturaFinal = definirTamanhoComponentes.getTamanhoAlturaTelaAcesso();
        } else {
            alturaFinal = janela.getjFrame().getSize().width;
            larguraFinal = janela.getjFrame().getSize().height;
            System.out.println("Impossível redimensionar");
        }

        int larguraInicial = tamanhoInicial.width;
        int alturaInicial = tamanhoInicial.height;

        // Diferença real
        double diferencaLargura = (double)(larguraFinal - larguraInicial);
        double diferencaAltura = (double)(alturaFinal - alturaInicial);

        contador = 0;

        Timer timer = new Timer(tempoDeAtualizacao, null);
        timer.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                if (contador < passos) {
                    double progresso = (double)(contador + 1) / passos;
                    int novaLargura = (int)(larguraInicial + diferencaLargura * progresso);
                    int novaAltura = (int)(alturaInicial + diferencaAltura * progresso);

                    janela.getjFrame().setSize(novaLargura, novaAltura);

                    Dimension tamanhoTela = Toolkit.getDefaultToolkit().getScreenSize();
                    int x = (tamanhoTela.width - novaLargura) / 2;
                    int y = (tamanhoTela.height - novaAltura) / 2;
                    janela.getjFrame().setLocation(x, y);
                    carregamento.porcentagemAtualBarra(contador);
                    contador++;
                } else {
                    janela.getjFrame().setSize(larguraFinal, alturaFinal);

                    Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
                    int x = (screenSize.width - larguraFinal) / 2;
                    int y = (screenSize.height - alturaFinal) / 2;
                    janela.getjFrame().setLocation(x, y);
                    timer.stop();
                }
                if (contador == passos - 1){
                    carregamento.porcentagemAtualBarra(contador + 1);
                    if (carregamento.getjProgressBar().getValue() == passos){
                        executarAcao.run();
                    }
                }
            }
        });
        timer.start();
    }

    public void carregamentoSemRedimensionamento(Runnable executarAcao) {
        // Pare qualquer animação anterior para não conflitar
        if (timerAtual != null && timerAtual.isRunning()) {
            timerAtual.stop();
        }

        final int[] contadorLocal = {0}; // contador independente deste timer
        timerAtual = new Timer(tempoDeAtualizacao, null);
        timerAtual.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (contadorLocal[0] < passos) {
                    carregamento.porcentagemAtualBarra(contadorLocal[0]);
                    contadorLocal[0]++;
                    return;
                }
                // Chegou ao fim: garante 100%, para o timer e executa a ação UMA única vez
                carregamento.porcentagemAtualBarra(passos);
                timerAtual.stop();
                executarAcao.run();
            }
        });
        timerAtual.setInitialDelay(0);
        timerAtual.start();
    }

    public void ajustarTamanhoPainel(int larguraPainel, int alturaPainel){
        painelCarregamento.setDimension(larguraPainel, alturaPainel);
    }

    public void removerCarregamento(Runnable criarPagina){
        janela.getjFrame().getContentPane().removeAll();
        janela.getjFrame().revalidate();
        janela.getjFrame().repaint();
        criarPagina.run();
        janela.getjFrame().pack();
        janela.getjFrame().setLocationRelativeTo(null);
        janela.getjFrame().revalidate();
        janela.getjFrame().repaint();
        janela.setVisible();
    }

    public void removerComponentes(){
        janela.getjFrame().getContentPane().removeAll();
        janela.getjFrame().revalidate();
        janela.getjFrame().repaint();
    }

    public TextoComSombra getTituloEllipse() {
        return tituloEllipse;
    }

    public BarraDeCarregamento getCarregamento() {
        return carregamento;
    }
}
