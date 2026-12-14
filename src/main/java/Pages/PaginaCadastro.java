package Pages;

import Manager.DefinirTamanhoComponentes;
import Manager.GerenciarClasses;
import Graphics.*;
import Manager.SemEspacos;
import Manager.Verificacoes;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.text.AbstractDocument;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class PaginaCadastro {

    // Classes //
    private final GerenciarClasses gerenciarClasses;
    private Janela janela;
    private DefinirTamanhoComponentes definirTamanhoComponentes;

    // Gráficos //
    private PainelGradiente painelCabecalho;
    private Painel painelDadosCadastro;

    private TextoComSombra tituloCadastro;

    private CaixaDeTexto caixaUsuario;
    private CaixaDeTexto caixaEMail;

    private CaixaDeSenha caixaDeSenha;
    private CaixaDeSenha caixaDeConfirmarSenha;

    private BotaoComBorda botaoCadastrar;

    private Texto textoAviso;
    private Texto cadastrarComGoogle;
    private Texto google;
    private Texto voltar;

    public PaginaCadastro(GerenciarClasses gerenciarClasses){
        this.gerenciarClasses = gerenciarClasses;
        this.definirTamanhoComponentes = gerenciarClasses.getDefinirTamanhoComponentes();
    }

    public void criarPagina(){
        janela = gerenciarClasses.getCriarJanela().getJanela();
        gerenciarClasses.getPaginaCarregamento().removerComponentes();
        janela.getjFrame().setMinimumSize(null);
        gerenciarClasses.getPaginaCarregamento().criarPainel(definirTamanhoComponentes.getTamanhoLarguraTelaCadastro(),
                definirTamanhoComponentes.getTamanhoAlturaPainelDadosCadastro());
        gerenciarClasses.getPaginaCarregamento().carregamento();
        gerenciarClasses.getPaginaCarregamento().redimensionarTela(() -> gerenciarClasses.getPaginaCarregamento().removerCarregamento(this::criarPaineis));
        janela.getjFrame().pack();
        janela.getjFrame().setLocationRelativeTo(null);
        janela.setVisible();
    }

    public void criarPaineis(){
        gerenciarClasses.getPaginaCarregamento().removerComponentes();
        painelCabecalho = gerenciarClasses.getChamarComponentes().chamarPainelGradiente(janela, Color.decode(gerenciarClasses.getPaginaLogin().ROXO_CLARO),
                Color.decode(gerenciarClasses.getPaginaLogin().ROXO_CLARO),
                definirTamanhoComponentes.getTamanhoLarguraTelaCadastro(),definirTamanhoComponentes.getTamanhoAlturaPainelCabecalhoCadastro(),
                0,1,0,0,0,0,0,0);
        painelDadosCadastro = gerenciarClasses.getChamarComponentes().chamarPainel(janela, new GridBagLayout(),
                definirTamanhoComponentes.getTamanhoLarguraTelaCadastro(),definirTamanhoComponentes.getTamanhoAlturaPainelDadosCadastro(),
                0,1,0,1,0,0,0,0);
        painelDadosCadastro.getJp().setBackground(Color.decode(gerenciarClasses.getPaginaLogin().ROXO_CLARO));
        modificarPainelTitulo();
//        System.out.println(definirTamanhoComponentes.getTamanhoAlturaPainelTituloCadastro() + " | " + definirTamanhoComponentes.getTamanhoAlturaPainelDadosCadastro());
    }

    public void modificarPainelTitulo(){
        painelCabecalho.definirCores(Color.decode(gerenciarClasses.getPaginaLogin().AZUL_ESCURO), Color.decode(gerenciarClasses.getPaginaLogin().ROXO));
        dadosCadastro();
    }

    public void dadosCadastro(){
        criarTextos();
        criarCaixasDeTexto();
        funcaoTextos();
        criarCaixasDeSenha();
        criarBotao();
        atualizarTextocaixaDeTextoSenha();
        mostrarJanela();
    }

    public void criarTextos(){
        tituloCadastro = gerenciarClasses.getChamarComponentes().chamarTextoComSombraEmPainelGradiente(painelCabecalho, "Cadastro", null,
                0,0,0, 0,0,0,0,0);
        tituloCadastro.setFont(gerenciarClasses.getFontes().tamanhoFonte(gerenciarClasses.getFontes().getFonteBaumans(),
                definirTamanhoComponentes.calcularTamanhoFonteTitulo(definirTamanhoComponentes.getTamanhoLarguraTelaAcesso(),
                        definirTamanhoComponentes.getTamanhoAlturaCabecalhoAcesso())));
        tituloCadastro.setForeground(Color.decode(gerenciarClasses.getPaginaLogin().BRANCO));

        textoAviso = gerenciarClasses.getChamarComponentes().chamarTexto(painelDadosCadastro, "", null,
                Color.decode(gerenciarClasses.getPaginaLogin().ROXO_CLARO), 1,1,0,0,0,0,definirTamanhoComponentes.calcularEspacamentoH3(
                        definirTamanhoComponentes.getTamanhoLarguraPainelBaixoAcesso(), definirTamanhoComponentes.getTamanhoAlturaPainelBaixoAcesso() * 2),
                0);
        textoAviso.getJl().setFont(gerenciarClasses.getFontes().tamanhoFonte(gerenciarClasses.getFontes().getFonteBeiruti(),
                definirTamanhoComponentes.calcularTamanhoTextoAcessoIncorreto(definirTamanhoComponentes.getTamanhoLarguraCaixaDeTexto(),
                        definirTamanhoComponentes.getTamanhoAlturaCaixaDeTexto())));

        cadastrarComGoogle = gerenciarClasses.getChamarComponentes().chamarTexto(painelDadosCadastro, "Cadastre-se com sua conta", null,
                Color.decode(gerenciarClasses.getPaginaLogin().AZUL_ESCURO), 1, 1,0,6, 0,0,0,0);
        cadastrarComGoogle.getJl().setFont(gerenciarClasses.getFontes().tamanhoFonte(gerenciarClasses.getFontes().getFonteBeiruti(),
                definirTamanhoComponentes.calcularTamanhoTextoCadastro(definirTamanhoComponentes.getTamanhoLarguraCaixaDeTexto(),
                        definirTamanhoComponentes.getTamanhoAlturaCaixaDeTexto())));

        google = gerenciarClasses.getChamarComponentes().chamarTexto(painelDadosCadastro, "Google", null,
                Color.decode(gerenciarClasses.getPaginaLogin().AZUL_LINK), 1, 1,0,7, 0,0,definirTamanhoComponentes.calcularEspacamentoH3(
                        definirTamanhoComponentes.getTamanhoLarguraPainelBaixoAcesso(), definirTamanhoComponentes.getTamanhoAlturaPainelBaixoAcesso()),0);
        google.getJl().setFont(gerenciarClasses.getFontes().tamanhoFonte(gerenciarClasses.getFontes().getFonteBeiruti(),
                definirTamanhoComponentes.calcularTamanhoTextoCadastro(definirTamanhoComponentes.getTamanhoLarguraCaixaDeTexto(),
                        definirTamanhoComponentes.getTamanhoAlturaCaixaDeTexto())));

        voltar = gerenciarClasses.getChamarComponentes().chamarTexto(painelDadosCadastro, "← Voltar para a tela de login", null,
                Color.decode(gerenciarClasses.getPaginaLogin().AZUL_LINK), 1, 1,0,8, 0,0,0,0);
        voltar.getJl().setFont(gerenciarClasses.getFontes().tamanhoFonte(gerenciarClasses.getFontes().getFonteBeiruti(),
                definirTamanhoComponentes.calcularTamanhoTextoCadastro(definirTamanhoComponentes.getTamanhoLarguraCaixaDeTexto(),
                        definirTamanhoComponentes.getTamanhoAlturaCaixaDeTexto())));

    }

    public void funcaoTextos(){
        google.getJl().addMouseListener(new MouseAdapter() {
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
                System.out.println("Abrir Google");
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                super.mouseReleased(e);
            }
        });

        voltar.getJl().addMouseListener(new MouseAdapter() {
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
                gerenciarClasses.getPaginaCarregamento().removerComponentes();
                gerenciarClasses.getPaginaCarregamento().criarPainel(definirTamanhoComponentes.getTamanhoLarguraTelaCadastro(),
                        definirTamanhoComponentes.getTamanhoAlturaTelaAcesso());
                gerenciarClasses.getPaginaCarregamento().carregamento();
                gerenciarClasses.getPaginaCarregamento().redimensionarTela(() -> gerenciarClasses.getPaginaCarregamento().removerCarregamento(
                        gerenciarClasses.getPaginaLogin()::criarPagina
                ));
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                super.mouseReleased(e);
            }
        });
    }

    public void criarCaixasDeTexto(){
        caixaUsuario = gerenciarClasses.getChamarComponentes().chamarCaixaDeTexto(painelDadosCadastro, definirTamanhoComponentes.getTamanhoLarguraCaixaDeTexto(),
                definirTamanhoComponentes.getTamanhoAlturaCaixaDeTexto(), 1, 1, 0, 1, 0, 0,
                definirTamanhoComponentes.calcularEspacamento(definirTamanhoComponentes.getTamanhoLarguraTelaCadastro(),
                        definirTamanhoComponentes.getTamanhoAlturaPainelDadosCadastro()) * 3, 0);
        caixaUsuario.getJt().setBorder(new Borda(10, Color.decode(gerenciarClasses.getPaginaLogin().AZUL_ESCURO), 3));
        caixaUsuario.getJt().setBackground(Color.decode(gerenciarClasses.getPaginaLogin().ROXO_CLARO));
        caixaUsuario.getJt().setFont(gerenciarClasses.getFontes().tamanhoFonte(gerenciarClasses.getFontes().getFonteBeiruti(),
                definirTamanhoComponentes.calcularTamanhoTextoCaixa(definirTamanhoComponentes.getTamanhoLarguraCaixaDeTexto(),
                        definirTamanhoComponentes.getTamanhoAlturaCaixaDeTexto())));
        caixaUsuario.setTextoFundo("Usuário");
        caixaUsuario.getJt().requestFocus(false);
        ((AbstractDocument) caixaUsuario.getJt().getDocument()).setDocumentFilter(new SemEspacos());

        caixaEMail = gerenciarClasses.getChamarComponentes().chamarCaixaDeTexto(painelDadosCadastro, definirTamanhoComponentes.getTamanhoLarguraCaixaDeTexto(),
                definirTamanhoComponentes.getTamanhoAlturaCaixaDeTexto(), 1, 1, 0, 2, 0, 0,
                definirTamanhoComponentes.calcularEspacamento(definirTamanhoComponentes.getTamanhoLarguraTelaCadastro(),
                        definirTamanhoComponentes.getTamanhoAlturaPainelDadosCadastro()) * 3, 0);
        caixaEMail.getJt().setBorder(new Borda(10, Color.decode(gerenciarClasses.getPaginaLogin().AZUL_ESCURO), 3));
        caixaEMail.getJt().setBackground(Color.decode(gerenciarClasses.getPaginaLogin().ROXO_CLARO));
        caixaEMail.getJt().setFont(gerenciarClasses.getFontes().tamanhoFonte(gerenciarClasses.getFontes().getFonteBeiruti(),
                definirTamanhoComponentes.calcularTamanhoTextoCaixa(definirTamanhoComponentes.getTamanhoLarguraCaixaDeTexto(),
                        definirTamanhoComponentes.getTamanhoAlturaCaixaDeTexto())));
        caixaEMail.setTextoFundo("E-mail");
        caixaEMail.getJt().requestFocus(false);
        ((AbstractDocument) caixaEMail.getJt().getDocument()).setDocumentFilter(new SemEspacos());

    }

    public void criarCaixasDeSenha(){
        caixaDeSenha = gerenciarClasses.getChamarComponentes().chamarCaixaDeSenha(painelDadosCadastro,
                definirTamanhoComponentes.getTamanhoLarguraCaixaDeTexto(), definirTamanhoComponentes.getTamanhoAlturaCaixaDeTexto(),
                1,1,0,3, 0,0, definirTamanhoComponentes.calcularEspacamento(
                        definirTamanhoComponentes.getTamanhoLarguraTelaCadastro(), definirTamanhoComponentes.getTamanhoAlturaPainelDadosCadastro()) * 3,0);
        caixaDeSenha.getJpf().setBorder(new Borda(10, Color.decode(gerenciarClasses.getPaginaLogin().AZUL_ESCURO), 3));
        caixaDeSenha.getJpf().setBackground(Color.decode(gerenciarClasses.getPaginaLogin().ROXO_CLARO));
        caixaDeSenha.getJpf().setFont(gerenciarClasses.getFontes().tamanhoFonte(gerenciarClasses.getFontes().getFonteBeiruti(),
                definirTamanhoComponentes.calcularTamanhoTextoCaixa(definirTamanhoComponentes.getTamanhoLarguraCaixaDeTexto(),
                        definirTamanhoComponentes.getTamanhoAlturaCaixaDeTexto())));
        ((AbstractDocument) caixaDeSenha.getJpf().getDocument()).setDocumentFilter(new SemEspacos());
        caixaDeSenha.getJpf().getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                gerenciarClasses.getVerificacoes().verificarConfirmacaoDeSenha(caixaDeSenha, caixaDeConfirmarSenha, textoAviso);
            }

            @Override
            public void removeUpdate(DocumentEvent e) {

            }

            @Override
            public void changedUpdate(DocumentEvent e) {

            }
        });
        caixaDeSenha.getJpf().requestFocus(false);

        caixaDeConfirmarSenha = gerenciarClasses.getChamarComponentes().chamarCaixaDeSenha(painelDadosCadastro,
                definirTamanhoComponentes.getTamanhoLarguraCaixaDeTexto(), definirTamanhoComponentes.getTamanhoAlturaCaixaDeTexto(),
                1,1,0,4, 0,0, definirTamanhoComponentes.calcularEspacamento(
                        definirTamanhoComponentes.getTamanhoLarguraTelaCadastro(), definirTamanhoComponentes.getTamanhoAlturaPainelDadosCadastro()) * 4,0);
        caixaDeConfirmarSenha.getJpf().setBorder(new Borda(10, Color.decode(gerenciarClasses.getPaginaLogin().AZUL_ESCURO), 3));
        caixaDeConfirmarSenha.getJpf().setBackground(Color.decode(gerenciarClasses.getPaginaLogin().ROXO_CLARO));
        caixaDeConfirmarSenha.getJpf().setFont(gerenciarClasses.getFontes().tamanhoFonte(gerenciarClasses.getFontes().getFonteBeiruti(),
                definirTamanhoComponentes.calcularTamanhoTextoCaixa(definirTamanhoComponentes.getTamanhoLarguraCaixaDeTexto(),
                        definirTamanhoComponentes.getTamanhoAlturaCaixaDeTexto())));
        ((AbstractDocument) caixaDeConfirmarSenha.getJpf().getDocument()).setDocumentFilter(new SemEspacos());
        caixaDeConfirmarSenha.getJpf().getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                gerenciarClasses.getVerificacoes().verificarConfirmacaoDeSenha(caixaDeSenha, caixaDeConfirmarSenha, textoAviso);
            }

            @Override
            public void removeUpdate(DocumentEvent e) {

            }

            @Override
            public void changedUpdate(DocumentEvent e) {

            }
        });
        caixaDeConfirmarSenha.getJpf().requestFocus(false);
    }

    public void atualizarTextocaixaDeTextoSenha() {
        String placeholderSenha = "Senha";
        String placeholderConfirmarSenha = "Confirmar_senha";

        caixaDeSenha.setEchoChar((char) 0);
        caixaDeSenha.getJpf().setText(placeholderSenha);
        caixaDeConfirmarSenha.setEchoChar((char) 0);
        caixaDeConfirmarSenha.getJpf().setText(placeholderConfirmarSenha);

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

        caixaDeConfirmarSenha.getJpf().addFocusListener(new java.awt.event.FocusAdapter() {
            @Override
            public void focusGained(java.awt.event.FocusEvent e) {
                if (caixaDeConfirmarSenha.getJpf().getText().equals(placeholderConfirmarSenha)) {
                    caixaDeConfirmarSenha.getJpf().setText("");
                    caixaDeConfirmarSenha.setEchoChar('•'); // volta a esconder
                }
            }

            @Override
            public void focusLost(java.awt.event.FocusEvent e) {
                if (caixaDeConfirmarSenha.getJpf().getText().isEmpty()) {
                    caixaDeConfirmarSenha.setEchoChar((char) 0);
                    caixaDeConfirmarSenha.getJpf().setText(placeholderConfirmarSenha);
                }
            }
        });
    }

    public void criarBotao(){

        botaoCadastrar = gerenciarClasses.getChamarComponentes().chamarBotaoComBorda(painelDadosCadastro, "Cadastre-se",
                definirTamanhoComponentes.getTamanhoLarguraCaixaDeTexto() + 3, definirTamanhoComponentes.getTamanhoAlturaCaixaDeTexto() + 3,
                1,1,0,5,0,0, definirTamanhoComponentes.calcularEspacamento(
                        definirTamanhoComponentes.getTamanhoLarguraPainelBaixoAcesso(), definirTamanhoComponentes.getTamanhoAlturaPainelBaixoAcesso()) * 2,0);
        botaoCadastrar.setBackground(Color.decode(gerenciarClasses.getPaginaLogin().AZUL_ESCURO));
        botaoCadastrar.setForeground(Color.decode(gerenciarClasses.getPaginaLogin().ROXO_CLARO));
        botaoCadastrar.setFont(gerenciarClasses.getFontes().tamanhoFonte(gerenciarClasses.getFontes().getFonteBeiruti(),
                definirTamanhoComponentes.calcularTamanhoTextoCaixa(definirTamanhoComponentes.getTamanhoLarguraCaixaDeTexto(),
                        definirTamanhoComponentes.getTamanhoAlturaCaixaDeTexto())));
        botaoCadastrar.setBorder(new Borda(10, Color.decode(gerenciarClasses.getPaginaLogin().ROXO_CLARO), 3));
        botaoCadastrar.setArredondamento(15);
        botaoCadastrar.requestFocus(true);
        botaoCadastrar.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                botaoCadastrar.setBackground(Color.decode(gerenciarClasses.getPaginaLogin().AZUL_ESCURO));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                botaoCadastrar.setBackground(Color.decode(gerenciarClasses.getPaginaLogin().AZUL_ESCURO));
            }

            @Override
            public void mousePressed(MouseEvent e) {
                botaoCadastrar.setBackground(Color.decode(gerenciarClasses.getPaginaLogin().AZUL_ESCURO_PRESSIONANDO));
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                botaoCadastrar.setBackground(Color.decode(gerenciarClasses.getPaginaLogin().AZUL_ESCURO));
            }
        });

        botaoCadastrar.setCliques(a -> funcaoBotaoCadastrar());
        botaoCadastrar.requestFocus();
    }

    public void funcaoBotaoCadastrar(){
        Verificacoes verificacoes = gerenciarClasses.getVerificacoes();
        if (verificacoes.verificarCamposVazios()){
            if (verificacoes.verificarConfirmacaoDeSenha(caixaDeSenha, caixaDeConfirmarSenha, textoAviso)){
                if (verificacoes.verificarEmail(caixaEMail, textoAviso)){
                    if (!verificacoes.verificarExistenciaEmail(caixaEMail.getJt().getText(), caixaEMail, textoAviso)){
                        if (!verificacoes.verificarUsuario(caixaUsuario.getJt().getText(), caixaUsuario, caixaDeConfirmarSenha, textoAviso)){
                            gerenciarClasses.getVerificarEmail().iniciarProcesso(caixaEMail.getJt().getText(), caixaUsuario.getJt().getText());
                            gerenciarClasses.getPaginaCarregamento().removerComponentes();
                            gerenciarClasses.getPaginaCarregamento().criarPainel(definirTamanhoComponentes.getTamanhoLarguraTelaCadastro(),
                                    definirTamanhoComponentes.getTamanhoAlturaTelaAcesso());
                            gerenciarClasses.getPaginaCarregamento().carregamento();
                            gerenciarClasses.getPaginaCarregamento().redimensionarTela(() -> gerenciarClasses.getPaginaCarregamento().removerCarregamento(() ->
                                    gerenciarClasses.getPaginaCodigo().criarPagina(caixaEMail.getJt().getText(), caixaUsuario.getJt().getText())
                            ));
                        } else {
                            textoAviso.getJl().setText("Esse nome de usuário já foi escolhido por alguém");
                            textoAviso.setColor(Color.decode(gerenciarClasses.getPaginaLogin().VERMELHO_MEDIO));
                        }
                    } else {
                        textoAviso.getJl().setText("E-mail já cadastrado");
                        textoAviso.setColor(Color.decode(gerenciarClasses.getPaginaLogin().VERMELHO_MEDIO));
                    }
                }
            }
        }
    }

    public void mostrarJanela(){
        janela.setVisible();
        SwingUtilities.invokeLater(() -> {
            janela.getjFrame().requestFocusInWindow();
        });
        janela.getjFrame().getRootPane().setDefaultButton(botaoCadastrar);
    }

    public Texto getTextoAviso() {
        return textoAviso;
    }

    public CaixaDeTexto getCaixaUsuario() {
        return caixaUsuario;
    }

    public CaixaDeTexto getCaixaEMail() {
        return caixaEMail;
    }

    public CaixaDeSenha getCaixaDeSenha() {
        return caixaDeSenha;
    }

    public CaixaDeSenha getCaixaDeConfirmarSenha() {
        return caixaDeConfirmarSenha;
    }
}
