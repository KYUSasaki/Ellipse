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

public class PaginaRedefinirSenha {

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

    private CaixaDeTexto caixaDeTextoEmail;

    private BotaoComBorda botaoEnviarCodigo;

    public PaginaRedefinirSenha(GerenciarClasses gerenciarClasses){
        this.gerenciarClasses = gerenciarClasses;
    }

    public void criarPagina(){
        janela = gerenciarClasses.getCriarJanela().getJanela();
        definirTamanhoComponentes = gerenciarClasses.getDefinirTamanhoComponentes();

        criarPainel();
        criarTextos();
        criarCaixaDeTexto();
        criarBotoes();
        mostrarJanela();
    }

    public void criarPainel(){
        painel = gerenciarClasses.getChamarComponentes().chamarPainel(janela, new GridBagLayout(), definirTamanhoComponentes.getTamanhoLarguraTelaAcesso(),
                definirTamanhoComponentes.getTamanhoAlturaTelaAcesso(), 0,0,0,0,0,0,0,0);
        painel.getJp().setBackground(Color.decode(gerenciarClasses.getPaginaLogin().ROXO_CLARO));
    }

    public void criarTextos(){
        textoTitulo = gerenciarClasses.getChamarComponentes().chamarTexto(painel, "Redefina sua senha", null, Color.decode(gerenciarClasses.getPaginaLogin().AZUL_ESCURO),
                1,1,0,0,0,0,definirTamanhoComponentes.calcularEspacamentoH3(
                        definirTamanhoComponentes.getTamanhoLarguraPainelBaixoAcesso(), definirTamanhoComponentes.getTamanhoAlturaPainelBaixoAcesso()),0);
        textoTitulo.getJl().setFont(gerenciarClasses.getFontes().tamanhoFonte(gerenciarClasses.getFontes().getFonteBeiruti(),
                definirTamanhoComponentes.calcularTamanhoFonteTextoH3(definirTamanhoComponentes.getTamanhoLarguraPainelBaixoAcesso(),
                        definirTamanhoComponentes.getTamanhoAlturaPainelBaixoAcesso())));

        textoErro = gerenciarClasses.getChamarComponentes().chamarTexto(painel, "", null,
                Color.decode(gerenciarClasses.getPaginaLogin().ROXO_CLARO), 1,1,0,1,0,0,definirTamanhoComponentes.calcularEspacamentoH3(
                        definirTamanhoComponentes.getTamanhoLarguraPainelBaixoAcesso(), definirTamanhoComponentes.getTamanhoAlturaPainelBaixoAcesso()),0);
        textoErro.getJl().setFont(gerenciarClasses.getFontes().tamanhoFonte(gerenciarClasses.getFontes().getFonteBeiruti(),
                definirTamanhoComponentes.calcularTamanhoTextoAcessoIncorreto(definirTamanhoComponentes.getTamanhoLarguraCaixaDeTexto(),
                        definirTamanhoComponentes.getTamanhoAlturaCaixaDeTexto())));

        textoCodigoEnviado = gerenciarClasses.getChamarComponentes().chamarTexto(painel, "", null, Color.decode(gerenciarClasses.getPaginaLogin().ROXO_CLARO), 1,
                1, 0, 3, 0, 0, 10,0);
        textoCodigoEnviado.getJl().setFont(gerenciarClasses.getFontes().tamanhoFonte(gerenciarClasses.getFontes().getFonteBeiruti(),
                definirTamanhoComponentes.calcularTamanhoTextoAcessoIncorreto(definirTamanhoComponentes.getTamanhoLarguraCaixaDeTexto(),
                        definirTamanhoComponentes.getTamanhoAlturaCaixaDeTexto())));

        textoMensagemCadastro = gerenciarClasses.getChamarComponentes().chamarTexto(painel, "Caso ainda não possua uma conta", null,
                Color.decode(gerenciarClasses.getPaginaLogin().AZUL_ESCURO), 1, 1,0,5, 0,0,0,0);
        textoMensagemCadastro.getJl().setFont(gerenciarClasses.getFontes().tamanhoFonte(gerenciarClasses.getFontes().getFonteBeiruti(),
                definirTamanhoComponentes.calcularTamanhoTextoCadastro(definirTamanhoComponentes.getTamanhoLarguraCaixaDeTexto(),
                        definirTamanhoComponentes.getTamanhoAlturaCaixaDeTexto())));

        textoCadastro = gerenciarClasses.getChamarComponentes().chamarTexto(painel, "cadastre-se", null,
                Color.decode(gerenciarClasses.getPaginaLogin().AZUL_LINK), 1, 1,0,6, 0,0,0,0);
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
                gerenciarClasses.getPaginaLogin().setErros(1);
                gerenciarClasses.getPaginaCadastro().criarPagina();
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                super.mouseReleased(e);
            }
        });
    }

    public void criarCaixaDeTexto(){
        caixaDeTextoEmail = gerenciarClasses.getChamarComponentes().chamarCaixaDeTexto(painel, definirTamanhoComponentes.getTamanhoLarguraCaixaDeTexto(),
                definirTamanhoComponentes.getTamanhoAlturaCaixaDeTexto(), 1, 1, 0, 2, 0, 0,
                definirTamanhoComponentes.calcularEspacamento(definirTamanhoComponentes.getTamanhoLarguraTelaCadastro(),
                        definirTamanhoComponentes.getTamanhoAlturaPainelDadosCadastro()) * 3, 0);
        caixaDeTextoEmail.getJt().setBorder(new Borda(10, Color.decode(gerenciarClasses.getPaginaLogin().AZUL_ESCURO), 3));
        caixaDeTextoEmail.getJt().setBackground(Color.decode(gerenciarClasses.getPaginaLogin().ROXO_CLARO));
        caixaDeTextoEmail.getJt().setFont(gerenciarClasses.getFontes().tamanhoFonte(gerenciarClasses.getFontes().getFonteBeiruti(),
                definirTamanhoComponentes.calcularTamanhoTextoCaixa(definirTamanhoComponentes.getTamanhoLarguraCaixaDeTexto(),
                        definirTamanhoComponentes.getTamanhoAlturaCaixaDeTexto())));
        caixaDeTextoEmail.setTextoFundo("E-mail");
        caixaDeTextoEmail.getJt().requestFocus(false);
        ((AbstractDocument) caixaDeTextoEmail.getJt().getDocument()).setDocumentFilter(new SemEspacos());
    }

    public void criarBotoes(){
        botaoEnviarCodigo = gerenciarClasses.getChamarComponentes().chamarBotaoComBorda(painel, "Verificar e-mail",
                definirTamanhoComponentes.getTamanhoLarguraCaixaDeTexto() + 3, definirTamanhoComponentes.getTamanhoAlturaCaixaDeTexto() + 3, 6,
                1, 0 ,4,0,0,definirTamanhoComponentes.calcularEspacamentoH3(
                        definirTamanhoComponentes.getTamanhoLarguraPainelBaixoAcesso(), definirTamanhoComponentes.getTamanhoAlturaPainelBaixoAcesso()) * 2,0);
        botaoEnviarCodigo.setBackground(Color.decode(gerenciarClasses.getPaginaLogin().AZUL_ESCURO));
        botaoEnviarCodigo.setForeground(Color.decode(gerenciarClasses.getPaginaLogin().ROXO_CLARO));
        botaoEnviarCodigo.setFont(gerenciarClasses.getFontes().tamanhoFonte(gerenciarClasses.getFontes().getFonteBeiruti(),
                definirTamanhoComponentes.calcularTamanhoTextoCaixa(definirTamanhoComponentes.getTamanhoLarguraCaixaDeTexto(),
                        definirTamanhoComponentes.getTamanhoAlturaCaixaDeTexto())));
        botaoEnviarCodigo.setBorder(new Borda(10, Color.decode(gerenciarClasses.getPaginaLogin().ROXO_CLARO), 3));
        botaoEnviarCodigo.setArredondamento(15);
        botaoEnviarCodigo.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                botaoEnviarCodigo.setBackground(Color.decode(gerenciarClasses.getPaginaLogin().AZUL_ESCURO_ENTRANDO));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                botaoEnviarCodigo.setBackground(Color.decode(gerenciarClasses.getPaginaLogin().AZUL_ESCURO));
            }

            @Override
            public void mousePressed(MouseEvent e) {
                botaoEnviarCodigo.setBackground(Color.decode(gerenciarClasses.getPaginaLogin().AZUL_ESCURO_PRESSIONANDO));
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                botaoEnviarCodigo.setBackground(Color.decode(gerenciarClasses.getPaginaLogin().AZUL_ESCURO_ENTRANDO));
            }
        });
        botaoEnviarCodigo.requestFocus();
        botaoEnviarCodigo.setCliques(a -> funcaoBotaoEnviarCodigo());
    }

    public void funcaoBotaoEnviarCodigo(){
        System.out.println("Acessando Página do código");
        if (gerenciarClasses.getVerificacoes().verificarExistenciaEmail(caixaDeTextoEmail.getJt().getText(), caixaDeTextoEmail, textoErro)){
            gerenciarClasses.getVerificarEmail().iniciarProcesso(caixaDeTextoEmail.getJt().getText(), gerenciarClasses.getVerificacoes().getUsuario());
            gerenciarClasses.getPaginaCarregamento().removerComponentes();
            gerenciarClasses.getPaginaCarregamento().criarPainel(definirTamanhoComponentes.getTamanhoLarguraTelaAcesso(),
                    definirTamanhoComponentes.getTamanhoAlturaTelaAcesso());
            gerenciarClasses.getPaginaCarregamento().carregamento();
            gerenciarClasses.getPaginaCarregamento().carregamentoSemRedimensionamento(() ->
                    gerenciarClasses.getPaginaCarregamento().removerCarregamento(() -> gerenciarClasses.getPaginaCodigo().criarPagina(
                            caixaDeTextoEmail.getJt().getText(), gerenciarClasses.getUsuarios().nomeUsuario(caixaDeTextoEmail.getJt().getText()))
                    ));
        }
    }

    public void mostrarJanela(){
        janela.setVisible();
        SwingUtilities.invokeLater(() -> {
            janela.getjFrame().requestFocusInWindow();
        });
        janela.getjFrame().getRootPane().setDefaultButton(botaoEnviarCodigo);
    }

    public Texto getTextoErro() {
        return textoErro;
    }

    public CaixaDeTexto getCaixaDeTextoEmail() {
        return caixaDeTextoEmail;
    }
}
