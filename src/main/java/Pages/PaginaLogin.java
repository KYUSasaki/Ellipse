package Pages;

import Graphics.*;
import Manager.DefinirTamanhoComponentes;
import Manager.GerenciarClasses;
import Manager.SemEspacos;

import javax.swing.*;
import javax.swing.text.AbstractDocument;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.Locale;

public class PaginaLogin {

    // Classes //
    private final GerenciarClasses gerenciarClasses;
    private DefinirTamanhoComponentes definirTamanhoComponentes;

    // Gráficos //
    private Janela janela;

    private PainelGradiente painelCabecalho;
    private Painel painelCarregamento;
    private Painel painelAcesso;
    private Painel painelDado;

    private TextoComSombra tituloEllipse;
    private Texto textoAcesso;
    private Texto textoAcessoIncorreto;
    private Texto textoMensagemCadastro;
    private Texto textoMudarSenha;
    private Texto textoCadastro;
    private Texto textoSorte;

    private Texto textoImagemDado;

    private CaixaDeTexto caixaDeTextoUsuario;

    private CaixaDeSenha caixaDeSenha;

    private BotaoComBorda botaoEntrar;

    private int erros = 1;
    private boolean clicouParaMudarSenha = false;
    private boolean clicouParaCadastrar = false;
    private boolean acessouConta = false;
    private String usuario = "";

    public final String AZUL_ESCURO = "#0B053D";
    public final String AZUL_ESCURO_ENTRANDO = "#120863";
    public final String AZUL_ESCURO_PRESSIONANDO = "#190B89";
    public final String AZUL_LINK = "#1F0EAE";
    public final String AZUL_VIBRANTE = "#1900FF";
    public final String ROXO = "#7D2DAC";
    public final String ROXO_CLARO = "#D6D2FF";
    public final String ROXO_MEDIO = "#BCB6FA";
    public final String ROXO_AZULADO = "#8C81FF";
    public final String ROXO_AZULADO_ESCURO = "#7366FA";
    public final String VERMELHO = "#FFA3A3";
    public final String VERMELHO_MEDIO = "#AF3E3E";
    public final String VERDE_LIMA = "#C8FF82";
    public final String VERDE_ENTRANDO = "#307473";
    public final String VERDE_CLICANDO = "#6E9887";
    public final String BRANCO = "#FFFFFF";

    public PaginaLogin(GerenciarClasses gerenciarClasses){
        this.gerenciarClasses = gerenciarClasses;
    }

    public void chamarJanela(){
        gerenciarClasses.getCriarJanela().mostrarJanela();
        definirTamanhoComponentes = gerenciarClasses.getDefinirTamanhoComponentes();
        definirTamanhoComponentes.definirTamanhos();
        gerenciarClasses.getCriarJanela().modificarJanela();
        janela = gerenciarClasses.getCriarJanela().getJanela();
        gerenciarClasses.getPaginaCarregamento().criarPagina();
        criarPagina();
    }

    public void criarPagina(){
        criarPaineis();
        criarTextos();
        ajustarEspacos();
        criarCaixasDeTexto();
        criarCaixasDeSenha();
        criarBotoes();
        atualizarTextoCaixaSenha();
        criarDado();
        mostrarJanela();
    }

    public void criarPaineis(){

        painelCabecalho = gerenciarClasses.getChamarComponentes().chamarPainelGradiente(janela, Color.decode(AZUL_ESCURO), Color.decode(ROXO),
                definirTamanhoComponentes.getTamanhoLarguraTelaAcesso(), definirTamanhoComponentes.getTamanhoAlturaCabecalhoAcesso(),
                2, 1,0,0,0,0,0,0);

        painelAcesso = gerenciarClasses.getChamarComponentes().chamarPainel(janela, new GridBagLayout(), definirTamanhoComponentes.getTamanhoLarguraPainelBaixoAcesso(),
                definirTamanhoComponentes.getTamanhoAlturaPainelBaixoAcesso(),
                1,0, 0,1, 0, 0,0,0);
        painelAcesso.getJp().setBackground(Color.decode(ROXO_CLARO));

        painelDado = gerenciarClasses.getChamarComponentes().chamarPainel(janela, new GridBagLayout(), definirTamanhoComponentes.getTamanhoLarguraPainelBaixoDoisDado(),
                definirTamanhoComponentes.getTamanhoAlturaPainelBaixoAcesso(),
                1,0, 1,1, 0, 0,0,0);
        painelDado.getJp().setBackground(Color.decode(ROXO_MEDIO));

//        System.out.println("Painel Cabeçalho: "+ definirTamanhoComponentes.getTamanhoLarguraCabecalhoAcesso() + " | " +
//                definirTamanhoComponentes.getTamanhoAlturaCabecalhoAcesso());
//
//        System.out.println("Painel Baixo: " + definirTamanhoComponentes.getTamanhoLarguraPainelBaixoAcesso() + " | " +
//                definirTamanhoComponentes.getTamanhoAlturaPainelBaixoAcesso());
    }

    public void criarTextos(){
        tituloEllipse = gerenciarClasses.getChamarComponentes().chamarTextoComSombraEmPainelGradiente(painelCabecalho, "Ellipse", null,
                0,0,0, 0,0,0,0,0);
        tituloEllipse.setFont(gerenciarClasses.getFontes().tamanhoFonte(gerenciarClasses.getFontes().getFonteBaumans(),
               definirTamanhoComponentes.calcularTamanhoFonteTitulo(definirTamanhoComponentes.getTamanhoLarguraTelaAcesso(),
                        definirTamanhoComponentes.getTamanhoAlturaCabecalhoAcesso())));
        tituloEllipse.setForeground(Color.decode(BRANCO));

        textoAcesso = gerenciarClasses.getChamarComponentes().chamarTexto(painelAcesso, "Acesse sua conta", null, Color.decode(AZUL_ESCURO),
                1,1,0,0,0,0,definirTamanhoComponentes.calcularEspacamentoH3(
                        definirTamanhoComponentes.getTamanhoLarguraPainelBaixoAcesso(), definirTamanhoComponentes.getTamanhoAlturaPainelBaixoAcesso()),0);
        textoAcesso.getJl().setFont(gerenciarClasses.getFontes().tamanhoFonte(gerenciarClasses.getFontes().getFonteBeiruti(),
                definirTamanhoComponentes.calcularTamanhoFonteTextoH3(definirTamanhoComponentes.getTamanhoLarguraPainelBaixoAcesso(),
                        definirTamanhoComponentes.getTamanhoAlturaPainelBaixoAcesso())));

        textoAcessoIncorreto = gerenciarClasses.getChamarComponentes().chamarTexto(painelAcesso, "", null,
                Color.decode(ROXO_CLARO), 1,1,0,1,0,0,definirTamanhoComponentes.calcularEspacamentoH3(
                        definirTamanhoComponentes.getTamanhoLarguraPainelBaixoAcesso(), definirTamanhoComponentes.getTamanhoAlturaPainelBaixoAcesso()),0);
        textoAcessoIncorreto.getJl().setFont(gerenciarClasses.getFontes().tamanhoFonte(gerenciarClasses.getFontes().getFonteBeiruti(),
                definirTamanhoComponentes.calcularTamanhoTextoAcessoIncorreto(definirTamanhoComponentes.getTamanhoLarguraCaixaDeTexto(),
                        definirTamanhoComponentes.getTamanhoAlturaCaixaDeTexto())));

        textoMudarSenha = gerenciarClasses.getChamarComponentes().chamarTexto(painelAcesso, "Não consigo acessar minha conta", null,
                Color.decode(AZUL_LINK), 1, 1,0,5, 0,0,definirTamanhoComponentes.calcularEspacamentoH3(
                        definirTamanhoComponentes.getTamanhoLarguraPainelBaixoAcesso(), definirTamanhoComponentes.getTamanhoAlturaPainelBaixoAcesso()) * 2,0);
        textoMudarSenha.getJl().setFont(gerenciarClasses.getFontes().tamanhoFonte(gerenciarClasses.getFontes().getFonteBeiruti(),
                definirTamanhoComponentes.calcularTamanhoTextoCadastro(definirTamanhoComponentes.getTamanhoLarguraCaixaDeTexto(),
                        definirTamanhoComponentes.getTamanhoAlturaCaixaDeTexto())));
        textoMudarSenha.getJl().addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                super.mouseEntered(e);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                super.mouseExited(e);
            }

            @Override
            public void mousePressed(MouseEvent e) {
                super.mousePressed(e);
                clicouParaMudarSenha = true;
                gerenciarClasses.getPaginaCarregamento().removerComponentes();
                gerenciarClasses.getPaginaCarregamento().criarPainel(definirTamanhoComponentes.getTamanhoLarguraTelaAcesso(),
                        definirTamanhoComponentes.getTamanhoAlturaTelaAcesso());
                gerenciarClasses.getPaginaCarregamento().carregamento();
                gerenciarClasses.getPaginaCarregamento().carregamentoSemRedimensionamento(() -> gerenciarClasses.getPaginaCarregamento().removerCarregamento(
                        gerenciarClasses.getPaginaRedefinirSenha()::criarPagina));
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                super.mouseReleased(e);
            }
        });

        textoMensagemCadastro = gerenciarClasses.getChamarComponentes().chamarTexto(painelAcesso, "Caso ainda não possua uma conta", null,
                Color.decode(AZUL_ESCURO), 1, 1,0,6, 0,0,0,0);
        textoMensagemCadastro.getJl().setFont(gerenciarClasses.getFontes().tamanhoFonte(gerenciarClasses.getFontes().getFonteBeiruti(),
                definirTamanhoComponentes.calcularTamanhoTextoCadastro(definirTamanhoComponentes.getTamanhoLarguraCaixaDeTexto(),
                        definirTamanhoComponentes.getTamanhoAlturaCaixaDeTexto())));

        textoCadastro = gerenciarClasses.getChamarComponentes().chamarTexto(painelAcesso, "cadastre-se", null,
                Color.decode(AZUL_LINK), 1, 1,0,7, 0,0,0,0);
        textoCadastro.getJl().setFont(gerenciarClasses.getFontes().tamanhoFonte(gerenciarClasses.getFontes().getFonteBeiruti(),
                definirTamanhoComponentes.calcularTamanhoTextoCadastro(definirTamanhoComponentes.getTamanhoLarguraCaixaDeTexto(),
                        definirTamanhoComponentes.getTamanhoAlturaCaixaDeTexto())));
        textoCadastro.getJl().addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                super.mouseEntered(e);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                super.mouseExited(e);
            }

            @Override
            public void mousePressed(MouseEvent e) {
                super.mousePressed(e);
                clicouParaCadastrar = true;
                gerenciarClasses.getPaginaCadastro().criarPagina();
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                super.mouseReleased(e);
            }
        });

        ////////////// PAINEL DADO /////////////////

        textoSorte = gerenciarClasses.getChamarComponentes().chamarTexto(painelDado, "Sua sorte", null, Color.decode(AZUL_ESCURO),
                1,1, 0, 0,0,0,definirTamanhoComponentes.calcularEspacamentoH3(
                        definirTamanhoComponentes.getTamanhoLarguraPainelBaixoAcesso(), definirTamanhoComponentes.getTamanhoAlturaPainelBaixoAcesso()),0);

        textoSorte.getJl().setFont(gerenciarClasses.getFontes().tamanhoFonte(gerenciarClasses.getFontes().getFonteBeiruti(),
                definirTamanhoComponentes.calcularTamanhoFonteTextoH3(definirTamanhoComponentes.getTamanhoLarguraPainelBaixoAcesso(),
                        definirTamanhoComponentes.getTamanhoAlturaPainelBaixoAcesso())));
    }

    public void ajustarEspacos(){
        painelCabecalho.setBorder(BorderFactory.createEmptyBorder(definirTamanhoComponentes.calcularEspacamentoTitulo(
                definirTamanhoComponentes.getTamanhoLarguraTelaAcesso(),
                definirTamanhoComponentes.getTamanhoAlturaCabecalhoAcesso()),0,0,0));
    }

    public void criarCaixasDeTexto(){
        caixaDeTextoUsuario = gerenciarClasses.getChamarComponentes().chamarCaixaDeTexto(painelAcesso, definirTamanhoComponentes.getTamanhoLarguraCaixaDeTexto(),
                definirTamanhoComponentes.getTamanhoAlturaCaixaDeTexto(), 1, 1, 0, 2, 0, 0,
                definirTamanhoComponentes.calcularEspacamento(definirTamanhoComponentes.getTamanhoLarguraPainelBaixoAcesso(),
                        definirTamanhoComponentes.getTamanhoAlturaPainelBaixoAcesso()), 0);
        caixaDeTextoUsuario.getJt().setBorder(new Borda(10, Color.decode(AZUL_ESCURO), 3));
        caixaDeTextoUsuario.getJt().setBackground(Color.decode(ROXO_CLARO));
        caixaDeTextoUsuario.getJt().setFont(gerenciarClasses.getFontes().tamanhoFonte(gerenciarClasses.getFontes().getFonteBeiruti(),
                definirTamanhoComponentes.calcularTamanhoTextoCaixa(definirTamanhoComponentes.getTamanhoLarguraCaixaDeTexto(),
                        definirTamanhoComponentes.getTamanhoAlturaCaixaDeTexto())));
        caixaDeTextoUsuario.setTextoFundo("Usuário");
        ((AbstractDocument) caixaDeTextoUsuario.getJt().getDocument()).setDocumentFilter(new SemEspacos());
//        System.out.println(definirTamanhoComponentes.getTamanhoLarguraCaixaDeTexto() + " | " +
//                definirTamanhoComponentes.getTamanhoAlturaCaixaDeTexto());

    }

    public void criarCaixasDeSenha(){
        caixaDeSenha = gerenciarClasses.getChamarComponentes().chamarCaixaDeSenha(painelAcesso,
                definirTamanhoComponentes.getTamanhoLarguraCaixaDeTexto(), definirTamanhoComponentes.getTamanhoAlturaCaixaDeTexto(),
                1,1,0,3, 0,0, definirTamanhoComponentes.calcularEspacamento(
                        definirTamanhoComponentes.getTamanhoLarguraPainelBaixoAcesso(), definirTamanhoComponentes.getTamanhoAlturaPainelBaixoAcesso()) * 3,0);
        caixaDeSenha.getJpf().setBorder(new Borda(10, Color.decode(AZUL_ESCURO), 3));
        caixaDeSenha.getJpf().setBackground(Color.decode(ROXO_CLARO));
        caixaDeSenha.getJpf().setFont(gerenciarClasses.getFontes().tamanhoFonte(gerenciarClasses.getFontes().getFonteBeiruti(),
                definirTamanhoComponentes.calcularTamanhoTextoCaixa(definirTamanhoComponentes.getTamanhoLarguraCaixaDeTexto(),
                        definirTamanhoComponentes.getTamanhoAlturaCaixaDeTexto())));
        ((AbstractDocument) caixaDeSenha.getJpf().getDocument()).setDocumentFilter(new SemEspacos());
    }

    public void atualizarTextoCaixaSenha() {
        String placeholderSenha = "Senha";

        caixaDeSenha.setEchoChar((char) 0);
        caixaDeSenha.getJpf().setText(placeholderSenha);

        caixaDeSenha.getJpf().addFocusListener(new java.awt.event.FocusAdapter() {
            @Override
            public void focusGained(java.awt.event.FocusEvent e) {
                if (caixaDeSenha.getJpf().getText().equals(placeholderSenha)) {
                    caixaDeSenha.getJpf().setText("");
                    caixaDeSenha.setEchoChar('•'); // volta a esconder
                }
            }

            @Override
            public void focusLost(java.awt.event.FocusEvent e) {
                if (caixaDeSenha.getJpf().getText().isEmpty()) {
                    caixaDeSenha.setEchoChar((char) 0);
                    caixaDeSenha.getJpf().setText(placeholderSenha);
                }
            }
        });
    }

    public void criarBotoes(){
        botaoEntrar = gerenciarClasses.getChamarComponentes().chamarBotaoComBorda(painelAcesso, "Entrar",
                definirTamanhoComponentes.getTamanhoLarguraCaixaDeTexto() + 3, definirTamanhoComponentes.getTamanhoAlturaCaixaDeTexto() + 3,
                1,1,0,4,0,0, definirTamanhoComponentes.calcularEspacamento(
                        definirTamanhoComponentes.getTamanhoLarguraPainelBaixoAcesso(), definirTamanhoComponentes.getTamanhoAlturaPainelBaixoAcesso()/2),0);
        botaoEntrar.setBackground(Color.decode(AZUL_ESCURO));
        botaoEntrar.setForeground(Color.decode(ROXO_CLARO));
        botaoEntrar.setFont(gerenciarClasses.getFontes().tamanhoFonte(gerenciarClasses.getFontes().getFonteBeiruti(),
                definirTamanhoComponentes.calcularTamanhoTextoCaixa(definirTamanhoComponentes.getTamanhoLarguraCaixaDeTexto(),
                        definirTamanhoComponentes.getTamanhoAlturaCaixaDeTexto())));
        botaoEntrar.setBorder(new Borda(10, Color.decode(ROXO_CLARO), 3));
        botaoEntrar.setArredondamento(15);
        botaoEntrar.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseEntered(MouseEvent e) {
                botaoEntrar.setBackground(Color.decode(AZUL_ESCURO_ENTRANDO));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                botaoEntrar.setBackground(Color.decode(AZUL_ESCURO));
            }

            @Override
            public void mousePressed(MouseEvent e) {
                botaoEntrar.setBackground(Color.decode(AZUL_ESCURO_PRESSIONANDO));
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                botaoEntrar.setBackground(Color.decode(AZUL_ESCURO_ENTRANDO));
            }
        });
        botaoEntrar.setCliques(a -> funcaoBotaoEntrar());
        botaoEntrar.requestFocus();
    }

    public void criarDado(){

        ImageIcon imagemIconeDado = gerenciarClasses.getImagens().getImagemDado();
        Image imagemDado = imagemIconeDado.getImage();
        Image imagemDadoRedimensionada = imagemDado.getScaledInstance(definirTamanhoComponentes.getTamanhoLarguraImagemDado(), definirTamanhoComponentes.getTamanhoAlturaImagemDado(), Image.SCALE_SMOOTH);
        ImageIcon imagemIconeDadoRedimensionada = new ImageIcon(imagemDadoRedimensionada);

        textoImagemDado = gerenciarClasses.getChamarComponentes().chamarTexto(painelDado, "", imagemIconeDadoRedimensionada,
                null, 1, 1, 0, 1, 0, 0, 0,0);

        painelDado.getJp().setBorder(BorderFactory.createEmptyBorder(0,0,definirTamanhoComponentes.calcularTamanhoBordaInvisivel(
                definirTamanhoComponentes.getTamanhoLarguraPainelBaixoDoisDado(), definirTamanhoComponentes.getTamanhoAlturaPainelBaixoAcesso()), 0));
    }

    public void mostrarJanela(){
        janela.getjFrame().setVisible(true);
        caixaDeTextoUsuario.getJt().requestFocus(false);
        janela.getjFrame().getRootPane().setDefaultButton(botaoEntrar);
        janela.getjFrame().requestFocusInWindow();
    }

    public void funcaoBotaoEntrar(){
        gerenciarClasses.getVerificacoes().iniciarVerificacoes();
        try {
            if (gerenciarClasses.getUsuarios().login(caixaDeTextoUsuario.getJt().getText(), caixaDeSenha.getJpf().getText(), caixaDeTextoUsuario,
                    caixaDeSenha, textoAcessoIncorreto)){
                usuario = caixaDeTextoUsuario.getJt().getText().toLowerCase(Locale.ROOT);
                acessouConta = true;
                gerenciarClasses.getPaginaCarregamento().removerComponentes();
                gerenciarClasses.getPaginaCarregamento().criarPainel(definirTamanhoComponentes.getTamanhoLarguraTelaCadastro(),
                        definirTamanhoComponentes.getTamanhoAlturaPainelBaixoAcesso());
                gerenciarClasses.getPaginaCarregamento().carregamento();
                gerenciarClasses.getPaginaCarregamento().redimensionarTela(() -> gerenciarClasses.getPaginaCarregamento().removerCarregamento(
                        gerenciarClasses.getPaginaMesas()::criarPagina));
                janela.getjFrame().pack();
                janela.setVisible();
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public Texto getTextoAcessoIncorreto() {
        return textoAcessoIncorreto;
    }

    public void setErros(int erros) {
        this.erros = erros;
    }

    public int getErros() {
        return erros;
    }

    public boolean isClicouParaMudarSenha() {
        return clicouParaMudarSenha;
    }

    public void setClicouParaMudarSenha(boolean clicouParaMudarSenha) {
        this.clicouParaMudarSenha = clicouParaMudarSenha;
    }

    public boolean isClicouParaCadastrar() {
        return clicouParaCadastrar;
    }

    public void setClicouParaCadastrar(boolean clicouParaCadastrar) {
        this.clicouParaCadastrar = clicouParaCadastrar;
    }

    public boolean isAcessouConta() {
        return acessouConta;
    }

    public void setAcessouConta(boolean acessouConta) {
        this.acessouConta = acessouConta;
    }

    public String getUsuario() {
        return usuario;
    }
}
