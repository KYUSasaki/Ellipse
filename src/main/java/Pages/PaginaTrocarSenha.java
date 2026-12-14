package Pages;

import Graphics.*;
import Manager.DefinirTamanhoComponentes;
import Manager.GerenciarClasses;
import Manager.SemEspacos;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.text.AbstractDocument;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class PaginaTrocarSenha {
    // CLASSES //
    private final GerenciarClasses gerenciarClasses;
    private Janela janela;
    private DefinirTamanhoComponentes definirTamanhoComponentes;

    // GRÁFICOS //
    private Painel painel;

    private Texto textoTitulo;
    private Texto textoErro;
    private Texto textoCodigoEnviado;
    private Texto textoMensagemCadastro;
    private Texto textoCadastro;

    private CaixaDeSenha caixaDeSenha;
    private CaixaDeSenha caixaDeConfirmarSenha;

    private BotaoComBorda botaoAtualizarSenha;

    public PaginaTrocarSenha(GerenciarClasses gerenciarClasses){
        this.gerenciarClasses = gerenciarClasses;
    }

    public void criarPagina(){
        janela = gerenciarClasses.getCriarJanela().getJanela();
        definirTamanhoComponentes = gerenciarClasses.getDefinirTamanhoComponentes();

        criarPainel();
        criarTextos();
        criarCaixasDeSenha();
        atualizarTextocaixaDeTextoSenha();
        criarBotoes();
        mostrarJanela();
    }

    public void criarPainel(){
        painel = gerenciarClasses.getChamarComponentes().chamarPainel(janela, new GridBagLayout(), definirTamanhoComponentes.getTamanhoLarguraTelaAcesso(),
                definirTamanhoComponentes.getTamanhoAlturaTelaAcesso(), 1,1,0,0,0,0,0,0);
        painel.getJp().setBackground(Color.decode(gerenciarClasses.getPaginaLogin().ROXO_CLARO));
    }

    public void criarTextos(){
        textoTitulo = gerenciarClasses.getChamarComponentes().chamarTexto(painel, "Redefina sua senha", null,
                Color.decode(gerenciarClasses.getPaginaLogin().AZUL_ESCURO), 1,1,0,0,0,0,
                definirTamanhoComponentes.calcularEspacamentoH3(
                        definirTamanhoComponentes.getTamanhoLarguraPainelBaixoAcesso(), definirTamanhoComponentes.getTamanhoAlturaPainelBaixoAcesso()),0);
        textoTitulo.getJl().setFont(gerenciarClasses.getFontes().tamanhoFonte(gerenciarClasses.getFontes().getFonteBeiruti(),
                definirTamanhoComponentes.calcularTamanhoFonteTextoH3(definirTamanhoComponentes.getTamanhoLarguraPainelBaixoAcesso(),
                        definirTamanhoComponentes.getTamanhoAlturaPainelBaixoAcesso())));

        textoErro = gerenciarClasses.getChamarComponentes().chamarTexto(painel, "", null,
                Color.decode(gerenciarClasses.getPaginaLogin().ROXO_CLARO), 1,1,0,1,0,0,
                definirTamanhoComponentes.calcularEspacamentoH3(definirTamanhoComponentes.getTamanhoLarguraPainelBaixoAcesso(),
                        definirTamanhoComponentes.getTamanhoAlturaPainelBaixoAcesso()),0);
        textoErro.getJl().setFont(gerenciarClasses.getFontes().tamanhoFonte(gerenciarClasses.getFontes().getFonteBeiruti(),
                definirTamanhoComponentes.calcularTamanhoTextoAcessoIncorreto(definirTamanhoComponentes.getTamanhoLarguraCaixaDeTexto(),
                        definirTamanhoComponentes.getTamanhoAlturaCaixaDeTexto())));

        textoCodigoEnviado = gerenciarClasses.getChamarComponentes().chamarTexto(painel, "", null, Color.decode(
                gerenciarClasses.getPaginaLogin().ROXO_CLARO), 1, 1, 0, 4, 0, 0, 10,0);
        textoCodigoEnviado.getJl().setFont(gerenciarClasses.getFontes().tamanhoFonte(gerenciarClasses.getFontes().getFonteBeiruti(),
                definirTamanhoComponentes.calcularTamanhoTextoAcessoIncorreto(definirTamanhoComponentes.getTamanhoLarguraCaixaDeTexto(),
                        definirTamanhoComponentes.getTamanhoAlturaCaixaDeTexto())));
    }

    public void criarCaixasDeSenha(){
        caixaDeSenha = gerenciarClasses.getChamarComponentes().chamarCaixaDeSenha(painel,
                definirTamanhoComponentes.getTamanhoLarguraCaixaDeTexto(), definirTamanhoComponentes.getTamanhoAlturaCaixaDeTexto(),
                1,1,0,2, 0,0, definirTamanhoComponentes.calcularEspacamento(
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
                gerenciarClasses.getVerificacoes().verificarConfirmacaoDeSenha(caixaDeSenha, caixaDeConfirmarSenha, textoErro);
            }

            @Override
            public void removeUpdate(DocumentEvent e) {

            }

            @Override
            public void changedUpdate(DocumentEvent e) {

            }
        });
        caixaDeSenha.getJpf().requestFocus(false);

        caixaDeConfirmarSenha = gerenciarClasses.getChamarComponentes().chamarCaixaDeSenha(painel,
                definirTamanhoComponentes.getTamanhoLarguraCaixaDeTexto(), definirTamanhoComponentes.getTamanhoAlturaCaixaDeTexto(),
                1,1,0,3, 0,0, definirTamanhoComponentes.calcularEspacamento(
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
                gerenciarClasses.getVerificacoes().verificarConfirmacaoDeSenha(caixaDeSenha, caixaDeConfirmarSenha, textoErro);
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

    public void criarBotoes(){
        botaoAtualizarSenha = gerenciarClasses.getChamarComponentes().chamarBotaoComBorda(painel, "Atualizar senha",
                definirTamanhoComponentes.getTamanhoLarguraCaixaDeTexto() + 3, definirTamanhoComponentes.getTamanhoAlturaCaixaDeTexto() + 3, 6,
                1, 0 ,4,0,0,definirTamanhoComponentes.calcularEspacamentoH3(
                        definirTamanhoComponentes.getTamanhoLarguraPainelBaixoAcesso(), definirTamanhoComponentes.getTamanhoAlturaPainelBaixoAcesso()) * 2,0);
        botaoAtualizarSenha.setBackground(Color.decode(gerenciarClasses.getPaginaLogin().AZUL_ESCURO));
        botaoAtualizarSenha.setForeground(Color.decode(gerenciarClasses.getPaginaLogin().ROXO_CLARO));
        botaoAtualizarSenha.setFont(gerenciarClasses.getFontes().tamanhoFonte(gerenciarClasses.getFontes().getFonteBeiruti(),
                definirTamanhoComponentes.calcularTamanhoTextoCaixa(definirTamanhoComponentes.getTamanhoLarguraCaixaDeTexto(),
                        definirTamanhoComponentes.getTamanhoAlturaCaixaDeTexto())));
        botaoAtualizarSenha.setBorder(new Borda(10, Color.decode(gerenciarClasses.getPaginaLogin().ROXO_CLARO), 3));
        botaoAtualizarSenha.setArredondamento(15);
        botaoAtualizarSenha.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                botaoAtualizarSenha.setBackground(Color.decode(gerenciarClasses.getPaginaLogin().AZUL_ESCURO_ENTRANDO));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                botaoAtualizarSenha.setBackground(Color.decode(gerenciarClasses.getPaginaLogin().AZUL_ESCURO));
            }

            @Override
            public void mousePressed(MouseEvent e) {
                botaoAtualizarSenha.setBackground(Color.decode(gerenciarClasses.getPaginaLogin().AZUL_ESCURO_PRESSIONANDO));
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                botaoAtualizarSenha.setBackground(Color.decode(gerenciarClasses.getPaginaLogin().AZUL_ESCURO_ENTRANDO));
            }
        });
        botaoAtualizarSenha.requestFocus();
        botaoAtualizarSenha.setCliques(a -> funcaobotaoAtualizarSenha());
    }

    public void funcaobotaoAtualizarSenha(){
        if (gerenciarClasses.getVerificacoes().verificarConfirmacaoDeSenha(caixaDeSenha, caixaDeConfirmarSenha, textoErro)){
            if (gerenciarClasses.getUsuarios().modificarSenha(gerenciarClasses.getPaginaRedefinirSenha().getCaixaDeTextoEmail().getJt().getText(),
                    caixaDeConfirmarSenha.getJpf().getText())){
                gerenciarClasses.getPaginaLogin().setErros(1);
                gerenciarClasses.getPaginaCarregamento().removerComponentes();
                gerenciarClasses.getPaginaCarregamento().criarPainel(definirTamanhoComponentes.getTamanhoLarguraTelaAcesso(),
                        definirTamanhoComponentes.getTamanhoAlturaTelaAcesso());
                gerenciarClasses.getPaginaCarregamento().carregamento();
                gerenciarClasses.getPaginaCarregamento().carregamentoSemRedimensionamento(() ->
                        gerenciarClasses.getPaginaCarregamento().removerCarregamento(gerenciarClasses.getPaginaLogin()::criarPagina));
            }
        }
    }

    public void mostrarJanela(){
        janela.setVisible();
        SwingUtilities.invokeLater(() -> {
            janela.getjFrame().requestFocusInWindow();
        });
        janela.getjFrame().getRootPane().setDefaultButton(botaoAtualizarSenha);
    }

    public Texto getTextoErro() {
        return textoErro;
    }
}
