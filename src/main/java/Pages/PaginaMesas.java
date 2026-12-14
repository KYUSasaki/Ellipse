package Pages;

import Graphics.*;
import Manager.DefinirTamanhoComponentes;
import Manager.GerenciarClasses;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;

public class PaginaMesas {

    // CLASSES //
    private final GerenciarClasses gerenciarClasses;
    private Janela janela;
    private DefinirTamanhoComponentes definirTamanhoComponentes;

    // GRÁFICOS //
    private Painel painelCabecalho;
    private Painel painelMesasGeral;
    private Painel painelMesasUm;
    private Painel painelMesasDois;
    private Painel painelMesasTres;
    private Painel painelMesasQuatro;
    private Painel painelMesasCinco;
    private Painel painelCabecalhoInformacoes;
    private Painel painelInformacoes;
    private Painel painelBotaoAcessarJogo;

    private Scroll scrollPainelMesas;

    private Texto textoMestrando;
    private Texto textoDivisao;
    private Texto textoJogando;
    private Texto textoTituloInformacoes;
    private Texto textoSubTituloInformacoes;
    private Texto textoDadosInformacoes;

    private BotaoComBorda botaoPerfil;
    private BotaoComBorda botaoSuasMesas;
    private BotaoComBorda botaoConfiguracoes;
    private JPanel botaoMesaMestre;
    private BotaoComBorda botaoNovoJogo;

    private List<String> mesasMestre;
    private int quantidadeMesasMestre;

    public PaginaMesas(GerenciarClasses gerenciarClasses){
        this.gerenciarClasses = gerenciarClasses;
    }

    public void criarPagina(){
        janela = gerenciarClasses.getCriarJanela().getJanela();
        definirTamanhoComponentes = gerenciarClasses.getDefinirTamanhoComponentes();

        informacoesMesa();
        criarPaineis();
        criarScroll();
        criarTextos();
        criarBotoes();
        criarMesas();
    }

    public void criarPaineis(){
        painelCabecalho = gerenciarClasses.getChamarComponentes().chamarPainel(janela, new GridBagLayout(), definirTamanhoComponentes.getTamanhoLarguraTelaTotal(),
                definirTamanhoComponentes.getTamanhoAlturaCabecalhoMesas(), 2, 1, 0 ,0,0,0,0,0);
        painelCabecalho.getJp().setBackground(Color.decode(gerenciarClasses.getPaginaLogin().AZUL_ESCURO));

        painelMesasUm = new Painel();
        painelMesasUm.setLayout(new FlowLayout(FlowLayout.LEFT, definirTamanhoComponentes.getDistanciaLargura(), definirTamanhoComponentes.getDistanciaAltura()));
        painelMesasUm.setDimension(definirTamanhoComponentes.getTamanhoLarguraPainelMesas(), definirTamanhoComponentes.getTamanhoAlturaPainelMesasUm());
        painelMesasUm.getJp().setBackground(Color.decode(gerenciarClasses.getPaginaLogin().ROXO_CLARO));

        painelMesasDois = new Painel();
        painelMesasDois.setLayout(new FlowLayout(FlowLayout.LEFT, definirTamanhoComponentes.getDistanciaLargura(), 0));
        painelMesasDois.setDimension(definirTamanhoComponentes.getTamanhoLarguraPainelMesas(), definirTamanhoComponentes.getTamanhoAlturaPainelMesasDois());
        painelMesasDois.getJp().setBackground(Color.decode(gerenciarClasses.getPaginaLogin().ROXO_CLARO));

        painelMesasTres = new Painel();
        painelMesasTres.setLayout(new FlowLayout(FlowLayout.LEFT, definirTamanhoComponentes.getDistanciaLargura(), 0));
        painelMesasTres.setDimension(definirTamanhoComponentes.getTamanhoLarguraPainelMesas(), definirTamanhoComponentes.getTamanhoAlturaPainelMesasTres());
        painelMesasTres.getJp().setBackground(Color.decode(gerenciarClasses.getPaginaLogin().ROXO_CLARO));

        painelMesasQuatro = new Painel();
        painelMesasQuatro.setLayout(new FlowLayout(FlowLayout.LEFT, definirTamanhoComponentes.getDistanciaLargura(), 0));
        painelMesasQuatro.setDimension(definirTamanhoComponentes.getTamanhoLarguraPainelMesas(), definirTamanhoComponentes.getTamanhoAlturaPainelMesasQuatro());
        painelMesasQuatro.getJp().setBackground(Color.decode(gerenciarClasses.getPaginaLogin().ROXO_CLARO));

        painelMesasCinco = new Painel();
        painelMesasCinco.setLayout(new FlowLayout(FlowLayout.LEFT, definirTamanhoComponentes.getDistanciaLargura(), 0));
        painelMesasCinco.setDimension(definirTamanhoComponentes.getTamanhoLarguraPainelMesas(), definirTamanhoComponentes.getTamanhoAlturaPainelMesasCinco());
        painelMesasCinco.getJp().setBackground(Color.decode(gerenciarClasses.getPaginaLogin().ROXO_CLARO));

        painelMesasGeral = new Painel();
        painelMesasGeral.setLayout(new BoxLayout(painelMesasGeral.getJp(), BoxLayout.Y_AXIS));
        painelMesasGeral.getJp().setBackground(Color.decode(gerenciarClasses.getPaginaLogin().ROXO_CLARO));
        painelMesasGeral.getJp().add(painelMesasUm.getJp());
        painelMesasGeral.getJp().add(painelMesasDois.getJp());
        painelMesasGeral.getJp().add(painelMesasTres.getJp());
        painelMesasGeral.getJp().add(painelMesasQuatro.getJp());
        painelMesasGeral.getJp().add(painelMesasCinco.getJp());

        painelCabecalhoInformacoes = gerenciarClasses.getChamarComponentes().chamarPainel(janela, new GridBagLayout(),
                definirTamanhoComponentes.getTamanhoLarguraPainelInformacoes(), definirTamanhoComponentes.getTamanhoAlturaPainelCabecalhoInformacoes(),
                1, 1, 1, 1, 0,0,0,0);
        painelCabecalhoInformacoes.getJp().setBackground(Color.decode(gerenciarClasses.getPaginaLogin().ROXO_MEDIO));

        painelInformacoes = gerenciarClasses.getChamarComponentes().chamarPainel(janela, new GridBagLayout(),
                definirTamanhoComponentes.getTamanhoLarguraPainelInformacoes(), definirTamanhoComponentes.getTamanhoAlturaPainelInformacoes(),
                1, 1, 1, 2, 0,0,0,0);
        painelInformacoes.getJp().setBackground(Color.decode(gerenciarClasses.getPaginaLogin().ROXO_MEDIO));

        painelBotaoAcessarJogo = gerenciarClasses.getChamarComponentes().chamarPainel(janela, new GridBagLayout(),
                definirTamanhoComponentes.getTamanhoLarguraPainelInformacoes(), definirTamanhoComponentes.getTamanhoAlturaPainelBotaoAcessarJogo(),
                1, 1, 1, 3, 0,0,0,0);
        painelBotaoAcessarJogo.getJp().setBackground(Color.decode(gerenciarClasses.getPaginaLogin().ROXO_MEDIO));
    }

    public void criarScroll(){
        scrollPainelMesas = gerenciarClasses.getChamarComponentes().chamarScroll(janela, painelMesasGeral.getJp(), Color.decode(gerenciarClasses.getPaginaLogin().ROXO_CLARO),
                definirTamanhoComponentes.getTamanhoLarguraPainelMesas(), definirTamanhoComponentes.getTamanhoAlturaGeralPainelMesas(),
                1, 3, 0, 1, 0,0,0,0);
        scrollPainelMesas.getjScrollPane().setBorder(null);
        scrollPainelMesas.retirarBarraHorizontal();
        scrollPainelMesas.customizarScrollBar(scrollPainelMesas.getjScrollBar(), Color.decode(gerenciarClasses.getPaginaLogin().AZUL_ESCURO));
    }

    public void criarTextos(){
        textoMestrando = gerenciarClasses.getChamarComponentes().chamarTexto(painelMesasUm, "Mestrando ▾", null, Color.decode(
                gerenciarClasses.getPaginaLogin().AZUL_ESCURO),
                1,1,0,0,0,0,definirTamanhoComponentes.calcularEspacamentoH3(
                        definirTamanhoComponentes.getTamanhoLarguraPainelBaixoAcesso(), definirTamanhoComponentes.getTamanhoAlturaPainelBaixoAcesso()),0);
        textoMestrando.getJl().setFont(gerenciarClasses.getFontes().tamanhoFonte(gerenciarClasses.getFontes().getFonteBeiruti(),
                definirTamanhoComponentes.calcularTamanhoFonteTextoH3(definirTamanhoComponentes.getTamanhoLarguraPainelBaixoAcesso(),
                        definirTamanhoComponentes.getTamanhoAlturaPainelBaixoAcesso())));
        textoMestrando.getJl().addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                super.mouseEntered(e);
                textoMestrando.setColor(Color.decode(gerenciarClasses.getPaginaLogin().VERDE_ENTRANDO));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                super.mouseExited(e);
                textoMestrando.setColor(Color.decode(gerenciarClasses.getPaginaLogin().AZUL_ESCURO));
            }

            @Override
            public void mousePressed(MouseEvent e) {
                super.mousePressed(e);
                textoMestrando.setColor(Color.decode(gerenciarClasses.getPaginaLogin().VERDE_CLICANDO));
                if (textoMestrando.getJl().getText().equals("Mestrando ▾")){
                    textoMestrando.getJl().setText("Mestrando ▴");
                    painelMesasDois.getJp().setVisible(false);
                    System.out.println("Subir!");
                } else {
                    textoMestrando.getJl().setText("Mestrando ▾");
                    System.out.println("Descer!");
                    painelMesasDois.getJp().setVisible(true);
                }
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                super.mouseReleased(e);
                textoMestrando.setColor(Color.decode(gerenciarClasses.getPaginaLogin().VERDE_ENTRANDO));
            }
        });

        textoDivisao = gerenciarClasses.getChamarComponentes().chamarTexto(painelMesasTres,
                "__________________________________________________________________________________", null, Color.decode(
                        gerenciarClasses.getPaginaLogin().AZUL_ESCURO),
                1,1,0,0,0,0,definirTamanhoComponentes.calcularEspacamentoH3(
                        definirTamanhoComponentes.getTamanhoLarguraPainelBaixoAcesso(), definirTamanhoComponentes.getTamanhoAlturaPainelBaixoAcesso()),0);
        textoDivisao.getJl().setFont(gerenciarClasses.getFontes().tamanhoFonte(gerenciarClasses.getFontes().getFonteBeiruti(),
                definirTamanhoComponentes.calcularTamanhoFonteTextoH3(definirTamanhoComponentes.getTamanhoLarguraPainelBaixoAcesso(),
                        definirTamanhoComponentes.getTamanhoAlturaPainelBaixoAcesso())));

        textoJogando = gerenciarClasses.getChamarComponentes().chamarTexto(painelMesasQuatro, "Jogando ▾", null, Color.decode(
                        gerenciarClasses.getPaginaLogin().AZUL_ESCURO),
                1,1,0,1,0,0,definirTamanhoComponentes.calcularEspacamentoH3(
                        definirTamanhoComponentes.getTamanhoLarguraPainelBaixoAcesso(), definirTamanhoComponentes.getTamanhoAlturaPainelBaixoAcesso()),0);
        textoJogando.getJl().setFont(gerenciarClasses.getFontes().tamanhoFonte(gerenciarClasses.getFontes().getFonteBeiruti(),
                definirTamanhoComponentes.calcularTamanhoFonteTextoH3(definirTamanhoComponentes.getTamanhoLarguraPainelBaixoAcesso(),
                        definirTamanhoComponentes.getTamanhoAlturaPainelBaixoAcesso())));
        textoJogando.getJl().addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                super.mouseEntered(e);
                textoJogando.setColor(Color.decode(gerenciarClasses.getPaginaLogin().VERDE_ENTRANDO));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                super.mouseExited(e);
                textoJogando.setColor(Color.decode(gerenciarClasses.getPaginaLogin().AZUL_ESCURO));
            }

            @Override
            public void mousePressed(MouseEvent e) {
                super.mousePressed(e);
                textoJogando.setColor(Color.decode(gerenciarClasses.getPaginaLogin().VERDE_CLICANDO));
                if (textoJogando.getJl().getText().equals("Jogando ▾")){
                    textoJogando.getJl().setText("Jogando ▴");
                    painelMesasCinco.getJp().setVisible(false);
                    System.out.println("Subir!");
                } else {
                    textoJogando.getJl().setText("Jogando ▾");
                    painelMesasCinco.getJp().setVisible(true);
                    System.out.println("Descer!");
                }
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                super.mouseReleased(e);
                textoJogando.setColor(Color.decode(gerenciarClasses.getPaginaLogin().VERDE_ENTRANDO));
            }
        });
    }

    public void criarBotoes(){
        botoesCabecalho();
        botoesMesasMestre();
    }

    public void botoesCabecalho(){
        botaoPerfil = gerenciarClasses.getChamarComponentes().chamarBotaoComBorda(painelCabecalho, "Perfil",
                definirTamanhoComponentes.getTamanhoLarguraBotaoCabecalhoMesas(), definirTamanhoComponentes.getTamanhoCaixaDeTextoCodigo(),
                1,1,0,0,0,0, 0,definirTamanhoComponentes.getTamanhoEspacoBotoesMesas());
        botaoPerfil.setBackground(Color.decode(gerenciarClasses.getPaginaLogin().ROXO_CLARO));
        botaoPerfil.setForeground(Color.decode(gerenciarClasses.getPaginaLogin().AZUL_ESCURO));
        botaoPerfil.setFont(gerenciarClasses.getFontes().tamanhoFonte(gerenciarClasses.getFontes().getFonteBeiruti(),
                definirTamanhoComponentes.calcularTamanhoTextoCaixa(definirTamanhoComponentes.getTamanhoLarguraCaixaDeTexto(),
                        definirTamanhoComponentes.getTamanhoAlturaCaixaDeTexto())));
        botaoPerfil.setBorder(new Borda(10, Color.decode(gerenciarClasses.getPaginaLogin().AZUL_ESCURO), 3));
        botaoPerfil.setArredondamento(15);
        botaoPerfil.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseEntered(MouseEvent e) {
                botaoPerfil.setBackground(Color.decode(gerenciarClasses.getPaginaLogin().ROXO_MEDIO));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                botaoPerfil.setBackground(Color.decode(gerenciarClasses.getPaginaLogin().ROXO_CLARO));
            }

            @Override
            public void mousePressed(MouseEvent e) {
                botaoPerfil.setBackground(Color.decode(gerenciarClasses.getPaginaLogin().ROXO_AZULADO));
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                botaoPerfil.setBackground(Color.decode(gerenciarClasses.getPaginaLogin().ROXO_MEDIO));
            }
        });
        botaoPerfil.setCliques(a -> funcaoBotaoPerfil());
        botaoPerfil.requestFocus();

        botaoSuasMesas = gerenciarClasses.getChamarComponentes().chamarBotaoComBorda(painelCabecalho, "Suas mesas",
                definirTamanhoComponentes.getTamanhoLarguraBotaoCabecalhoMesas(), definirTamanhoComponentes.getTamanhoCaixaDeTextoCodigo(),
                1,1,1,0,0,0, 0,definirTamanhoComponentes.getTamanhoEspacoBotoesMesas());
        botaoSuasMesas.setBackground(Color.decode(gerenciarClasses.getPaginaLogin().ROXO_MEDIO));
        botaoSuasMesas.setForeground(Color.decode(gerenciarClasses.getPaginaLogin().AZUL_ESCURO));
        botaoSuasMesas.setFont(gerenciarClasses.getFontes().tamanhoFonte(gerenciarClasses.getFontes().getFonteBeiruti(),
                definirTamanhoComponentes.calcularTamanhoTextoCaixa(definirTamanhoComponentes.getTamanhoLarguraCaixaDeTexto(),
                        definirTamanhoComponentes.getTamanhoAlturaCaixaDeTexto())));
        botaoSuasMesas.setBorder(new Borda(10, Color.decode(gerenciarClasses.getPaginaLogin().AZUL_ESCURO), 3));
        botaoSuasMesas.setArredondamento(15);
        botaoSuasMesas.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseEntered(MouseEvent e) {
                botaoSuasMesas.setBackground(Color.decode(gerenciarClasses.getPaginaLogin().ROXO_AZULADO));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                botaoSuasMesas.setBackground(Color.decode(gerenciarClasses.getPaginaLogin().ROXO_MEDIO));
            }

            @Override
            public void mousePressed(MouseEvent e) {
                botaoSuasMesas.setBackground(Color.decode(gerenciarClasses.getPaginaLogin().ROXO_AZULADO_ESCURO));
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                botaoSuasMesas.setBackground(Color.decode(gerenciarClasses.getPaginaLogin().ROXO_AZULADO));
            }
        });

        botaoConfiguracoes = gerenciarClasses.getChamarComponentes().chamarBotaoComBorda(painelCabecalho, "Configurações",
                definirTamanhoComponentes.getTamanhoLarguraBotaoCabecalhoMesas(), definirTamanhoComponentes.getTamanhoCaixaDeTextoCodigo(),
                1,1,2,0,0,0, 0,0);
        botaoConfiguracoes.setBackground(Color.decode(gerenciarClasses.getPaginaLogin().ROXO_CLARO));
        botaoConfiguracoes.setForeground(Color.decode(gerenciarClasses.getPaginaLogin().AZUL_ESCURO));
        botaoConfiguracoes.setFont(gerenciarClasses.getFontes().tamanhoFonte(gerenciarClasses.getFontes().getFonteBeiruti(),
                definirTamanhoComponentes.calcularTamanhoTextoCaixa(definirTamanhoComponentes.getTamanhoLarguraCaixaDeTexto(),
                        definirTamanhoComponentes.getTamanhoAlturaCaixaDeTexto())));
        botaoConfiguracoes.setBorder(new Borda(10, Color.decode(gerenciarClasses.getPaginaLogin().AZUL_ESCURO), 3));
        botaoConfiguracoes.setArredondamento(15);
        botaoConfiguracoes.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseEntered(MouseEvent e) {
                botaoConfiguracoes.setBackground(Color.decode(gerenciarClasses.getPaginaLogin().ROXO_MEDIO));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                botaoConfiguracoes.setBackground(Color.decode(gerenciarClasses.getPaginaLogin().ROXO_CLARO));
            }

            @Override
            public void mousePressed(MouseEvent e) {
                botaoConfiguracoes.setBackground(Color.decode(gerenciarClasses.getPaginaLogin().ROXO_AZULADO));
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                botaoConfiguracoes.setBackground(Color.decode(gerenciarClasses.getPaginaLogin().ROXO_MEDIO));
            }
        });
        botaoConfiguracoes.setCliques(a -> funcaoBotaoConfiguracoes());
        botaoConfiguracoes.requestFocus();
    }

    public void botoesMesasMestre(){
        if (quantidadeMesasMestre > 0){
            botaoMesaMestre = new JPanel();
            botaoMesaMestre.setPreferredSize(new Dimension(350,350));
            botaoMesaMestre.setBackground(Color.pink);
            painelMesasDois.getJp().add(botaoMesaMestre);
            System.out.println(mesasMestre.get(0));
        }
    }

    public void funcaoBotaoPerfil(){

    }

    public void funcaoBotaoConfiguracoes(){

    }

    public void criarMesas(){

    }

//    public void aumentarDivisao(){
//        while(){
//
//        }
//    }

    public void informacoesMesa(){
        mesasMestre = gerenciarClasses.getUsuarios().mesasMestre(gerenciarClasses.getPaginaLogin().getUsuario());
        quantidadeMesasMestre = mesasMestre.size();
        System.out.println(mesasMestre + " Quantidade de mesas: " + quantidadeMesasMestre);

    }
}
