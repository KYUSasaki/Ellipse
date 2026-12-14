package Pages;

import Graphics.*;
import Manager.ApenasNumeros;
import Manager.DefinirTamanhoComponentes;
import Manager.GerenciarClasses;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.text.AbstractDocument;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

public class PaginaCodigo {

    private final GerenciarClasses gerenciarClasses;
    private DefinirTamanhoComponentes definirTamanhoComponentes;

    private Janela janela;

    private Painel painelVerificarCodigo;

    private Texto textoTituloPagina;
    private Texto textoErroCodigo;
    private Texto textoTempoRestante;
    private Texto textoMensagemReenviarCodigo;
    private Texto textoReenviarCodigo;

    private CaixaDeTexto caixaDeTextoCodUm;
    private CaixaDeTexto caixaDeTextoCodDois;
    private CaixaDeTexto caixaDeTextoCodTres;
    private CaixaDeTexto caixaDeTextoCodQuatro;
    private CaixaDeTexto caixaDeTextoCodCinco;
    private CaixaDeTexto caixaDeTextoCodSeis;

    private BotaoComBorda botaoVerificarCodigo;

    private String codigoDigitado;
    private final int tempoInicial = 5 * 60;
    private final int[] tempoSegundos = {tempoInicial};
    private int minutos;
    private int segundos;

    private ScheduledExecutorService scheduler;
    private ScheduledFuture<?> future;

    public PaginaCodigo (GerenciarClasses gerenciarClasses){
        this.gerenciarClasses = gerenciarClasses;
    }

    public void criarPagina(String email, String usuario){
        janela = gerenciarClasses.getCriarJanela().getJanela();
        definirTamanhoComponentes = gerenciarClasses.getDefinirTamanhoComponentes();

        redefinirTempo();
        criarPaineis();
        criarTextos();
        tempoValidacao();
        funcaoTextos(email, usuario);
        criarCaixasDeTexto();
        criarBotoes();
        apagarCodigo();
        mostrarJanela();
    }

    public void redefinirTempo(){
        tempoSegundos[0] = tempoInicial;
    }

    public void criarPaineis(){
        painelVerificarCodigo = gerenciarClasses.getChamarComponentes().chamarPainel(janela, new GridBagLayout(), definirTamanhoComponentes.getTamanhoLarguraTelaAcesso(),
                definirTamanhoComponentes.getTamanhoAlturaTelaAcesso(), 0,0,0,0,0,0,0,0);
        painelVerificarCodigo.getJp().setBorder(new EmptyBorder(definirTamanhoComponentes.getTamanhoAlturaTelaAcesso() / 6, 0, 0, 0));
        painelVerificarCodigo.getJp().setBackground(Color.decode(gerenciarClasses.getPaginaLogin().ROXO_CLARO));
    }

    public void criarTextos(){
        textoTituloPagina = gerenciarClasses.getChamarComponentes().chamarTexto(painelVerificarCodigo, "Digite o código de verificação", null,
                Color.decode(gerenciarClasses.getPaginaLogin().AZUL_ESCURO), 6,1,0,0,0,0,definirTamanhoComponentes.calcularEspacamentoH3(
                        definirTamanhoComponentes.getTamanhoLarguraPainelBaixoAcesso(), definirTamanhoComponentes.getTamanhoAlturaPainelBaixoAcesso()),0);
        textoTituloPagina.getJl().setFont(gerenciarClasses.getFontes().tamanhoFonte(gerenciarClasses.getFontes().getFonteBeiruti(),
                definirTamanhoComponentes.calcularTamanhoFonteTextoH3(definirTamanhoComponentes.getTamanhoLarguraPainelBaixoAcesso(),
                        definirTamanhoComponentes.getTamanhoAlturaPainelBaixoAcesso())));


        textoErroCodigo = gerenciarClasses.getChamarComponentes().chamarTexto(painelVerificarCodigo, "O código digitado está incorreto ou expirado", null,
                Color.decode(gerenciarClasses.getPaginaLogin().ROXO_CLARO), 6, 1, 0, 1, 0,0, definirTamanhoComponentes.calcularEspacamentoH3(
                        definirTamanhoComponentes.getTamanhoLarguraPainelBaixoAcesso(), definirTamanhoComponentes.getTamanhoAlturaPainelBaixoAcesso()) * 3,0);
        textoErroCodigo.getJl().setFont(gerenciarClasses.getFontes().tamanhoFonte(gerenciarClasses.getFontes().getFonteBeiruti(),
                definirTamanhoComponentes.calcularTamanhoTextoAcessoIncorreto(definirTamanhoComponentes.getTamanhoLarguraCaixaDeTexto(),
                        definirTamanhoComponentes.getTamanhoAlturaCaixaDeTexto())));

        textoTempoRestante = gerenciarClasses.getChamarComponentes().chamarTexto(painelVerificarCodigo, "", null, Color.decode(gerenciarClasses.getPaginaLogin().AZUL_ESCURO), 6,
                1, 0, 3, 0, 0, 10,0);
        textoTempoRestante.getJl().setFont(gerenciarClasses.getFontes().tamanhoFonte(gerenciarClasses.getFontes().getFonteBeiruti(),
                definirTamanhoComponentes.calcularTamanhoTextoAcessoIncorreto(definirTamanhoComponentes.getTamanhoLarguraCaixaDeTexto(),
                        definirTamanhoComponentes.getTamanhoAlturaCaixaDeTexto())));

        textoMensagemReenviarCodigo = gerenciarClasses.getChamarComponentes().chamarTexto(painelVerificarCodigo, "Caso o código não esteja funcionando,",
                null, Color.decode(gerenciarClasses.getPaginaLogin().AZUL_ESCURO), 6, 1, 0, 5,0,0,0,0);
        textoMensagemReenviarCodigo.getJl().setFont(gerenciarClasses.getFontes().tamanhoFonte(gerenciarClasses.getFontes().getFonteBeiruti(),
                definirTamanhoComponentes.calcularTamanhoTextoAcessoIncorreto(definirTamanhoComponentes.getTamanhoLarguraCaixaDeTexto(),
                        definirTamanhoComponentes.getTamanhoAlturaCaixaDeTexto())));

        textoReenviarCodigo = gerenciarClasses.getChamarComponentes().chamarTexto(painelVerificarCodigo, "reenvie-o",
                null, Color.decode(gerenciarClasses.getPaginaLogin().AZUL_VIBRANTE), 6, 1, 0, 6,0,0,0,0);
        textoReenviarCodigo.getJl().setFont(gerenciarClasses.getFontes().tamanhoFonte(gerenciarClasses.getFontes().getFonteBeiruti(),
                definirTamanhoComponentes.calcularTamanhoTextoAcessoIncorreto(definirTamanhoComponentes.getTamanhoLarguraCaixaDeTexto(),
                        definirTamanhoComponentes.getTamanhoAlturaCaixaDeTexto())));
    }

    public void tempoValidacao(){
        Timer timer = new Timer(1000, null);
        timer.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (tempoSegundos[0] > 0) {
                    minutos = tempoSegundos[0] / 60;
                    segundos = tempoSegundos[0] % 60;
                    textoTempoRestante.getJl().setText(String.format("O código irá expirar em %d:%02d", minutos, segundos));
                    textoTempoRestante.setColor(Color.decode(gerenciarClasses.getPaginaLogin().AZUL_ESCURO));
                    tempoSegundos[0]--;
                } else {
                    textoTempoRestante.getJl().setText("O código expirou");
                    textoTempoRestante.setColor(Color.decode("#AF3E3E"));
                    timer.stop();
                }
            }
        });
        timer.setInitialDelay(0);
        timer.start();
    }

    public void funcaoTextos(String email, String usuario){
        textoReenviarCodigo.getJl().addMouseListener(new MouseAdapter() {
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
                if (tempoSegundos[0] <= 0){
                    gerenciarClasses.getVerificarEmail().iniciarProcesso(email, usuario);
                    tempoSegundos[0] = tempoInicial;
                    tempoValidacao();
                    apagarCodigo();
                    textoErroCodigo.setColor(Color.decode(gerenciarClasses.getPaginaLogin().ROXO_CLARO));
                } else {
                    textoErroCodigo.getJl().setText(String.format("Aguarde %d:%02d para reenviar seu código", minutos, segundos));
                    textoErroCodigo.setColor(Color.decode("#AF3E3E"));
                }
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                super.mouseReleased(e);
            }
        });
    }

    public void criarCaixasDeTexto(){
        caixaDeTextoCodUm = gerenciarClasses.getChamarComponentes().chamarCaixaDeTexto(painelVerificarCodigo, definirTamanhoComponentes.getTamanhoCaixaDeTextoCodigo(),
                definirTamanhoComponentes.getTamanhoCaixaDeTextoCodigo(),  1, 1, 0,
                2, 0,15,definirTamanhoComponentes.calcularEspacamentoH3(
                        definirTamanhoComponentes.getTamanhoLarguraTelaAcesso(), definirTamanhoComponentes.getTamanhoAlturaTelaAcesso()) * 2,20);
        caixaDeTextoCodUm.getJt().setBorder(new Borda(10, Color.decode(gerenciarClasses.getPaginaLogin().AZUL_ESCURO), 3));
        caixaDeTextoCodUm.getJt().setBackground(Color.decode(gerenciarClasses.getPaginaLogin().ROXO_CLARO));
        caixaDeTextoCodUm.getJt().setFont(gerenciarClasses.getFontes().tamanhoFonte(gerenciarClasses.getFontes().getFonteBeiruti(),
                definirTamanhoComponentes.calcularTamanhoTextoCaixa(definirTamanhoComponentes.getTamanhoLarguraCaixaDeTexto(),
                        definirTamanhoComponentes.getTamanhoAlturaCaixaDeTexto())));
        caixaDeTextoCodUm.getJt().setHorizontalAlignment(JTextField.CENTER);
        ((AbstractDocument) caixaDeTextoCodUm.getJt().getDocument()).setDocumentFilter(new ApenasNumeros());
        caixaDeTextoCodUm.getJt().requestFocus(true);

        caixaDeTextoCodDois = gerenciarClasses.getChamarComponentes().chamarCaixaDeTexto(painelVerificarCodigo, definirTamanhoComponentes.getTamanhoCaixaDeTextoCodigo(),
                definirTamanhoComponentes.getTamanhoCaixaDeTextoCodigo(),  1, 1, 1,
                2, 0,0,definirTamanhoComponentes.calcularEspacamentoH3(
                        definirTamanhoComponentes.getTamanhoLarguraTelaAcesso(), definirTamanhoComponentes.getTamanhoAlturaTelaAcesso()) * 2, 20);
        caixaDeTextoCodDois.getJt().setBorder(new Borda(10, Color.decode(gerenciarClasses.getPaginaLogin().AZUL_ESCURO), 3));
        caixaDeTextoCodDois.getJt().setBackground(Color.decode(gerenciarClasses.getPaginaLogin().ROXO_CLARO));
        caixaDeTextoCodDois.getJt().setFont(gerenciarClasses.getFontes().tamanhoFonte(gerenciarClasses.getFontes().getFonteBeiruti(),
                definirTamanhoComponentes.calcularTamanhoTextoCaixa(definirTamanhoComponentes.getTamanhoLarguraCaixaDeTexto(),
                        definirTamanhoComponentes.getTamanhoAlturaCaixaDeTexto())));
        caixaDeTextoCodDois.getJt().setHorizontalAlignment(JTextField.CENTER);
        ((AbstractDocument) caixaDeTextoCodDois.getJt().getDocument()).setDocumentFilter(new ApenasNumeros());

        caixaDeTextoCodTres = gerenciarClasses.getChamarComponentes().chamarCaixaDeTexto(painelVerificarCodigo, definirTamanhoComponentes.getTamanhoCaixaDeTextoCodigo(),
                definirTamanhoComponentes.getTamanhoCaixaDeTextoCodigo(),  1, 1, 2,
                2, 0,0,definirTamanhoComponentes.calcularEspacamentoH3(
                        definirTamanhoComponentes.getTamanhoLarguraTelaAcesso(), definirTamanhoComponentes.getTamanhoAlturaTelaAcesso()) * 2,20);
        caixaDeTextoCodTres.getJt().setBorder(new Borda(10, Color.decode(gerenciarClasses.getPaginaLogin().AZUL_ESCURO), 3));
        caixaDeTextoCodTres.getJt().setBackground(Color.decode(gerenciarClasses.getPaginaLogin().ROXO_CLARO));
        caixaDeTextoCodTres.getJt().setFont(gerenciarClasses.getFontes().tamanhoFonte(gerenciarClasses.getFontes().getFonteBeiruti(),
                definirTamanhoComponentes.calcularTamanhoTextoCaixa(definirTamanhoComponentes.getTamanhoLarguraCaixaDeTexto(),
                        definirTamanhoComponentes.getTamanhoAlturaCaixaDeTexto())));
        caixaDeTextoCodTres.getJt().setHorizontalAlignment(JTextField.CENTER);
        ((AbstractDocument) caixaDeTextoCodTres.getJt().getDocument()).setDocumentFilter(new ApenasNumeros());

        caixaDeTextoCodQuatro = gerenciarClasses.getChamarComponentes().chamarCaixaDeTexto(painelVerificarCodigo, definirTamanhoComponentes.getTamanhoCaixaDeTextoCodigo(),
                definirTamanhoComponentes.getTamanhoCaixaDeTextoCodigo(),  1, 1, 3,
                2, 0,0,definirTamanhoComponentes.calcularEspacamentoH3(
                        definirTamanhoComponentes.getTamanhoLarguraTelaAcesso(), definirTamanhoComponentes.getTamanhoAlturaTelaAcesso()) * 2,20);
        caixaDeTextoCodQuatro.getJt().setBorder(new Borda(10, Color.decode(gerenciarClasses.getPaginaLogin().AZUL_ESCURO), 3));
        caixaDeTextoCodQuatro.getJt().setBackground(Color.decode(gerenciarClasses.getPaginaLogin().ROXO_CLARO));
        caixaDeTextoCodQuatro.getJt().setFont(gerenciarClasses.getFontes().tamanhoFonte(gerenciarClasses.getFontes().getFonteBeiruti(),
                definirTamanhoComponentes.calcularTamanhoTextoCaixa(definirTamanhoComponentes.getTamanhoLarguraCaixaDeTexto(),
                        definirTamanhoComponentes.getTamanhoAlturaCaixaDeTexto())));
        caixaDeTextoCodQuatro.getJt().setHorizontalAlignment(JTextField.CENTER);
        ((AbstractDocument) caixaDeTextoCodQuatro.getJt().getDocument()).setDocumentFilter(new ApenasNumeros());

        caixaDeTextoCodCinco = gerenciarClasses.getChamarComponentes().chamarCaixaDeTexto(painelVerificarCodigo, definirTamanhoComponentes.getTamanhoCaixaDeTextoCodigo(),
                definirTamanhoComponentes.getTamanhoCaixaDeTextoCodigo(),  1, 1, 4,
                2, 0,0,definirTamanhoComponentes.calcularEspacamentoH3(
                        definirTamanhoComponentes.getTamanhoLarguraTelaAcesso(), definirTamanhoComponentes.getTamanhoAlturaTelaAcesso()) * 2,20);
        caixaDeTextoCodCinco.getJt().setBorder(new Borda(10, Color.decode(gerenciarClasses.getPaginaLogin().AZUL_ESCURO), 3));
        caixaDeTextoCodCinco.getJt().setBackground(Color.decode(gerenciarClasses.getPaginaLogin().ROXO_CLARO));
        caixaDeTextoCodCinco.getJt().setFont(gerenciarClasses.getFontes().tamanhoFonte(gerenciarClasses.getFontes().getFonteBeiruti(),
                definirTamanhoComponentes.calcularTamanhoTextoCaixa(definirTamanhoComponentes.getTamanhoLarguraCaixaDeTexto(),
                        definirTamanhoComponentes.getTamanhoAlturaCaixaDeTexto())));
        caixaDeTextoCodCinco.getJt().setHorizontalAlignment(JTextField.CENTER);
        ((AbstractDocument) caixaDeTextoCodCinco.getJt().getDocument()).setDocumentFilter(new ApenasNumeros());

        caixaDeTextoCodSeis = gerenciarClasses.getChamarComponentes().chamarCaixaDeTexto(painelVerificarCodigo, definirTamanhoComponentes.getTamanhoCaixaDeTextoCodigo(),
                definirTamanhoComponentes.getTamanhoCaixaDeTextoCodigo(),  1, 1, 5,
                2, 0,0,definirTamanhoComponentes.calcularEspacamentoH3(
                        definirTamanhoComponentes.getTamanhoLarguraTelaAcesso(), definirTamanhoComponentes.getTamanhoAlturaTelaAcesso()) * 2,20);
        caixaDeTextoCodSeis.getJt().setBorder(new Borda(10, Color.decode(gerenciarClasses.getPaginaLogin().AZUL_ESCURO), 3));
        caixaDeTextoCodSeis.getJt().setBackground(Color.decode(gerenciarClasses.getPaginaLogin().ROXO_CLARO));
        caixaDeTextoCodSeis.getJt().setFont(gerenciarClasses.getFontes().tamanhoFonte(gerenciarClasses.getFontes().getFonteBeiruti(),
                definirTamanhoComponentes.calcularTamanhoTextoCaixa(definirTamanhoComponentes.getTamanhoLarguraCaixaDeTexto(),
                        definirTamanhoComponentes.getTamanhoAlturaCaixaDeTexto())));
        caixaDeTextoCodSeis.getJt().setHorizontalAlignment(JTextField.CENTER);
        ((AbstractDocument) caixaDeTextoCodSeis.getJt().getDocument()).setDocumentFilter(new ApenasNumeros());

        caixaDeTextoCodUm.getJt().getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                caixaDeTextoCodDois.getJt().requestFocus(true);
            }

            @Override
            public void removeUpdate(DocumentEvent e) {

            }

            @Override
            public void changedUpdate(DocumentEvent e) {

            }
        });

        caixaDeTextoCodDois.getJt().getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                caixaDeTextoCodTres.getJt().requestFocus(true);
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                caixaDeTextoCodUm.getJt().requestFocus(true);
            }

            @Override
            public void changedUpdate(DocumentEvent e) {

            }
        });

        caixaDeTextoCodTres.getJt().getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                caixaDeTextoCodQuatro.getJt().requestFocus(true);
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                caixaDeTextoCodDois.getJt().requestFocus(true);
            }

            @Override
            public void changedUpdate(DocumentEvent e) {

            }
        });

        caixaDeTextoCodQuatro.getJt().getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                caixaDeTextoCodCinco.getJt().requestFocus(true);
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                caixaDeTextoCodTres.getJt().requestFocus(true);
            }

            @Override
            public void changedUpdate(DocumentEvent e) {

            }
        });

        caixaDeTextoCodCinco.getJt().getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                caixaDeTextoCodSeis.getJt().requestFocus(true);
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                caixaDeTextoCodQuatro.getJt().requestFocus(true);
            }

            @Override
            public void changedUpdate(DocumentEvent e) {

            }
        });

        caixaDeTextoCodSeis.getJt().getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {

            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                caixaDeTextoCodCinco.getJt().requestFocus(true);
            }

            @Override
            public void changedUpdate(DocumentEvent e) {

            }
        });
    }

    public void criarBotoes(){
        botaoVerificarCodigo = gerenciarClasses.getChamarComponentes().chamarBotaoComBorda(painelVerificarCodigo, "Verificar código",
                definirTamanhoComponentes.getTamanhoLarguraCaixaDeTexto() + 3, definirTamanhoComponentes.getTamanhoAlturaCaixaDeTexto() + 3, 6,
                1, 0 ,4,0,0,definirTamanhoComponentes.calcularEspacamentoH3(
                        definirTamanhoComponentes.getTamanhoLarguraPainelBaixoAcesso(), definirTamanhoComponentes.getTamanhoAlturaPainelBaixoAcesso()) * 2,0);
        botaoVerificarCodigo.setBackground(Color.decode(gerenciarClasses.getPaginaLogin().AZUL_ESCURO));
        botaoVerificarCodigo.setForeground(Color.decode(gerenciarClasses.getPaginaLogin().ROXO_CLARO));
        botaoVerificarCodigo.setFont(gerenciarClasses.getFontes().tamanhoFonte(gerenciarClasses.getFontes().getFonteBeiruti(),
                definirTamanhoComponentes.calcularTamanhoTextoCaixa(definirTamanhoComponentes.getTamanhoLarguraCaixaDeTexto(),
                        definirTamanhoComponentes.getTamanhoAlturaCaixaDeTexto())));
        botaoVerificarCodigo.setBorder(new Borda(10, Color.decode(gerenciarClasses.getPaginaLogin().ROXO_CLARO), 3));
        botaoVerificarCodigo.setArredondamento(15);
        botaoVerificarCodigo.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                botaoVerificarCodigo.setBackground(Color.decode("#120863"));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                botaoVerificarCodigo.setBackground(Color.decode(gerenciarClasses.getPaginaLogin().AZUL_ESCURO));
            }

            @Override
            public void mousePressed(MouseEvent e) {
                botaoVerificarCodigo.setBackground(Color.decode("#190B89"));
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                botaoVerificarCodigo.setBackground(Color.decode("#120863"));
            }
        });

        botaoVerificarCodigo.setCliques(a -> funcaoBotaoVerificarCodigo());
    }

    public void apagarCodigo(){
        scheduler = Executors.newScheduledThreadPool(1);
        future = scheduler.schedule(() -> {
            gerenciarClasses.getVerificarEmail().setCodigo("");
            System.out.println("Código apagado!");
        }, tempoSegundos[0] - 1, TimeUnit.SECONDS);
    }

    public void funcaoBotaoVerificarCodigo(){
        codigoDigitado = caixaDeTextoCodUm.getJt().getText() +
                caixaDeTextoCodDois.getJt().getText() +
                caixaDeTextoCodTres.getJt().getText() +
                caixaDeTextoCodQuatro.getJt().getText() +
                caixaDeTextoCodCinco.getJt().getText() +
                caixaDeTextoCodSeis.getJt().getText();

        String codigoCorreto = gerenciarClasses.getVerificarEmail().getCodigo();

        if (!codigoCorreto.isEmpty() && codigoDigitado.equals(codigoCorreto)) {

            gerenciarClasses.getPaginaCodigo().getTextoErroCodigo()
                    .setColor(Color.decode(gerenciarClasses.getPaginaLogin().ROXO_CLARO)); // limpa erro

            tempoSegundos[0] = 1;

            if (gerenciarClasses.getPaginaLogin().isClicouParaCadastrar()){
                gerenciarClasses.getPaginaLogin().setClicouParaCadastrar(false);
                try {
                    gerenciarClasses.getUsuarios().cadastrarUsuarios(
                            gerenciarClasses.getPaginaCadastro().getCaixaUsuario().getJt().getText(),
                            gerenciarClasses.getPaginaCadastro().getCaixaEMail().getJt().getText(),
                            gerenciarClasses.getPaginaCadastro().getCaixaDeConfirmarSenha().getJpf().getText()
                    );
                } catch (Exception e) {
                    System.out.println("Impossível adicionar ao banco de dados!");
                    throw new RuntimeException(e);
                }

                gerenciarClasses.getPaginaCarregamento().removerComponentes();
                gerenciarClasses.getPaginaCarregamento()
                        .criarPainel(definirTamanhoComponentes.getTamanhoLarguraTelaAcesso(),
                                definirTamanhoComponentes.getTamanhoAlturaTelaAcesso());
                gerenciarClasses.getPaginaCarregamento().carregamento();
                gerenciarClasses.getPaginaCarregamento()
                        .carregamentoSemRedimensionamento(() ->
                                gerenciarClasses.getPaginaCarregamento()
                                        .removerCarregamento(
                                                gerenciarClasses.getPaginaLogin()::criarPagina));
                return;
            }

            if (gerenciarClasses.getPaginaLogin().getErros() >= 1 || gerenciarClasses.getPaginaLogin().isClicouParaMudarSenha()) {
                gerenciarClasses.getPaginaLogin().setClicouParaMudarSenha(false);
                gerenciarClasses.getPaginaCarregamento().removerComponentes();
                gerenciarClasses.getPaginaCarregamento()
                        .criarPainel(definirTamanhoComponentes.getTamanhoLarguraTelaAcesso(),
                                definirTamanhoComponentes.getTamanhoAlturaTelaAcesso());
                gerenciarClasses.getPaginaCarregamento().carregamento();

                gerenciarClasses.getPaginaCarregamento()
                        .carregamentoSemRedimensionamento(() -> {
                            gerenciarClasses.getPaginaCarregamento().removerCarregamento(
                                    gerenciarClasses.getPaginaTrocarSenha()::criarPagina
                            );
                        });

            }
        } else {
            gerenciarClasses.getPaginaCodigo()
                    .getTextoErroCodigo()
                    .setColor(Color.decode("#AF3E3E"));
        }
    }

    public void mostrarJanela(){
        janela.setVisible();
        janela.getjFrame().getRootPane().setDefaultButton(botaoVerificarCodigo);
    }

    public Texto getTextoErroCodigo() {
        return textoErroCodigo;
    }

    public int[] getTempoSegundos() {
        return tempoSegundos;
    }

    public Painel getPainelVerificarCodigo() {
        return painelVerificarCodigo;
    }
}
