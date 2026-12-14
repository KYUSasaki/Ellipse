package Manager;

import java.awt.*;

public class DefinirTamanhoComponentes {

    // Classes //
    private final GerenciarClasses gerenciarClasses;
    private final Dimension tamanhoTela = Toolkit.getDefaultToolkit().getScreenSize();

    // Tamanho dos componentes //
    /// Tamanho tela total
    private final int tamanhoLarguraTelaTotal = tamanhoTela.width;
    private final int tamanhoAlturaTelaTotal = tamanhoTela.height;

    /// TELA DE LOGIN ///
    /// Tamanho da janela da tela de login
    private int tamanhoLarguraTelaAcesso;
    private int tamanhoAlturaTelaAcesso;

    /// Tamanho do cabeçalho da tela de login (Ele possui a mesma largura da tela de acesso, logo só adicionamos a altura deste cabeçalho)
    private int tamanhoAlturaCabecalhoAcesso;

    /// Tamanho do painel esquerdo da tela de login
    private int tamanhoLarguraPainelBaixoAcesso;
    private int tamanhoAlturaPainelBaixoAcesso;

    /// Tamanho da largura do painel direito da tela de login (Eles tem a mesma altura do painel de acesso, por isso só precisei definir sua largura)
    private int tamanhoLarguraPainelBaixoDoisDado;

    /// Tamanho padrão das caixas de texto do sistema (Usado também como referência para o tamanho de botões)
    private int tamanhoLarguraCaixaDeTexto;
    private int tamanhoAlturaCaixaDeTexto;

    /// Tamanho da imagem do Dado (Futuramente devemos mudar pra que a imagem não se distorça)
    private int tamanhoLarguraImagemDado;
    private int tamanhoAlturaImagemDado;

    /// TELA DE CADASTRO ///
    /// Tamanho da janela da tela de cadastro
    private int tamanhoLarguraTelaCadastro;
    private int tamanhoAlturaTelaCadastro;

    /// Tamanho do painel de cabeçalho da tela de cadastro
    private int tamanhoAlturaPainelCabecalhoCadastro;
    private int tamanhoAlturaPainelDadosCadastro;

    /// TELA VERIFICAÇÃO DE DUAS ETAPAS ///
    /// Tamanho das caixas que recebem o código de verificação (Largura e altura possuem o mesmo tamanho)
    private int tamanhoCaixaDeTextoCodigo;

    /// TELA DE MESAS ///
    /// Tamanho do cabeçalho da tela de mesas (Como a tela fica em "full screen" o tamanho de largura do painel é o tamanho total da tela do usuário)
    private int tamanhoAlturaCabecalhoMesas;

    /// Espaço entre os botões do cabeçalho da tela de mesas
    private int tamanhoEspacoBotoesMesas;

    /// Tamanho do painel onde as mesas do jogador ficam
    private int tamanhoLarguraPainelMesas;
    private int tamanhoAlturaGeralPainelMesas;
    private int tamanhoAlturaPainelMesasUm;
    private int tamanhoAlturaPainelMesasDois;
    private int tamanhoAlturaPainelMesasTres;
    private int tamanhoAlturaPainelMesasQuatro;
    private int tamanhoAlturaPainelMesasCinco;

    /// Tamanho do painel lateral direito de informações da tela de mesas (A largura de todos esses paineis são a mesma, apenas a altura é modificada)
    private int tamanhoLarguraPainelInformacoes;

    /// Tamanho do painel de cabeçalho do painel de informações
    private int tamanhoAlturaPainelCabecalhoInformacoes;

    /// Tamanho do painel de informações
    private int tamanhoAlturaPainelInformacoes;

    /// Tamanho do painel onde o botão para acessar o jogo fica
    private int tamanhoAlturaPainelBotaoAcessarJogo;

    /// Tamanho do botão da tela de Mesas
    private int tamanhoLarguraBotaoCabecalhoMesas;

    /// Distância entre os componentes da tela de mesas
    private int distanciaLargura;
    private int distanciaAltura;

    public DefinirTamanhoComponentes(GerenciarClasses gerenciarClasses){
        this.gerenciarClasses = gerenciarClasses;
    }

    public void definirTamanhos(){
        /// Todos os tamanhos definidos foram baseados na resolução 1920px x 1080px
        int tamanhoLarguraTela = gerenciarClasses.getCriarJanela().getJanela().getHorizontalSize(); /// 1920px
        int tamanhoAlturaTela = gerenciarClasses.getCriarJanela().getJanela().getVerticalSize(); /// 1080px
        tamanhoLarguraTelaAcesso = (int) (tamanhoLarguraTela * 0.4692708333333333); /// 901px
        tamanhoAlturaTelaAcesso = (int) (tamanhoAlturaTela * 0.5037); /// 543px
        tamanhoAlturaCabecalhoAcesso = (int) (tamanhoAlturaTelaAcesso * 0.2063789868667917); /// 112px
        gerenciarClasses.getDividirComSobra().dividirComSobra(tamanhoLarguraTelaAcesso, 2);
        tamanhoLarguraPainelBaixoAcesso = gerenciarClasses.getDividirComSobra().getResultado()[0]; /// 451px
        tamanhoLarguraPainelBaixoDoisDado = gerenciarClasses.getDividirComSobra().getResultado()[1]; /// 450px
        tamanhoAlturaPainelBaixoAcesso = (int) (tamanhoAlturaTelaAcesso * 0.7974217311233886); /// 433px
        tamanhoLarguraCaixaDeTexto = (int) (tamanhoLarguraTela * 0.1229166666666667); /// 236px
        tamanhoAlturaCaixaDeTexto = (int) (tamanhoAlturaTela * 0.03703703703703704); /// 40px
        tamanhoLarguraImagemDado = (int) (tamanhoLarguraPainelBaixoDoisDado * 0.5388026607538803); /// 242px
        tamanhoAlturaImagemDado = (int) (tamanhoAlturaPainelBaixoAcesso * 0.4503464203233256); /// 195px
        tamanhoLarguraTelaCadastro = (int) (tamanhoLarguraTela * 0.2927291666666667); /// 562px
        tamanhoAlturaTelaCadastro = (int) (tamanhoAlturaTela * 0.6445648148148148); /// 696px
        tamanhoAlturaPainelCabecalhoCadastro = (int) (tamanhoAlturaTela * 0.1018518518518519); /// 110px
        tamanhoAlturaPainelDadosCadastro = (int) (tamanhoAlturaTela * 0.5428703703703704); /// 586px
        tamanhoCaixaDeTextoCodigo = (int) (tamanhoLarguraTela * 0.0260416666666667); /// 50px
        tamanhoAlturaCabecalhoMesas = (int) (tamanhoAlturaTela * 0.0925925925925926); /// 100px
        tamanhoLarguraPainelMesas = (int) (tamanhoLarguraTela * 0.7854166666666667); /// 1508px
        tamanhoAlturaGeralPainelMesas = (int) (tamanhoAlturaTela * 0.9074074074074074); /// 980px
        tamanhoAlturaPainelMesasUm = (int) (tamanhoAlturaTela * 0.0981481481481481); /// 106px
        tamanhoAlturaPainelMesasDois = (int) (tamanhoAlturaTela * 0.3564814814814815); /// 385px
        tamanhoAlturaPainelMesasTres = (int) (tamanhoAlturaTela * 0.0305555555555556); /// 33px
        tamanhoAlturaPainelMesasQuatro = (int) (tamanhoAlturaTela * 0.0694444444444444); /// 75px
        tamanhoAlturaPainelMesasCinco = (int) (tamanhoAlturaTela * 0.3527777777777778); /// 381px
        tamanhoAlturaPainelCabecalhoInformacoes = (int) (tamanhoAlturaTela * 0.0564814814814815); /// 61px
        tamanhoLarguraPainelInformacoes = (int) (tamanhoLarguraTela * 0.2145833333333333); /// 411px
        tamanhoAlturaPainelInformacoes = (int) (tamanhoAlturaTela * 0.7518518518518519); /// 812px
        tamanhoAlturaPainelBotaoAcessarJogo = (int) (tamanhoAlturaTela * 0.0990740740740741); /// 107px
        tamanhoEspacoBotoesMesas = (int) (tamanhoLarguraTela * 0.10625); /// 204px
        tamanhoLarguraBotaoCabecalhoMesas = (int) (tamanhoAlturaTela * 0.2925925925925926); /// 316px
        distanciaLargura = (int) (tamanhoLarguraTela * 0.0411458333333333); /// 79px
        distanciaAltura = (int) (tamanhoAlturaTela * 0.0518518518518519); /// 56px
    }

    public int calcularTamanhoFonteTitulo(int larguraPainelTitulo, int alturaPainelTitulo){
        int referencia = 46;
        int tamanhoFonteLargura = (int)((float) referencia / 901 * larguraPainelTitulo);
        int tamanhoFonteAltura = (int)((float) referencia / 112 * alturaPainelTitulo);
        return Math.min(tamanhoFonteLargura, tamanhoFonteAltura);
    }

    public int calcularEspacamentoTitulo(int larguraPainelAcesso, int alturaPainelAcesso){
        int referencia = 5;
        int tamanhoEspacamentoLargura = (int)((float) referencia / 901 * larguraPainelAcesso);
        int tamanhoEspacamentoAltura = (int)((float) referencia / 112 * alturaPainelAcesso);
        return Math.min(tamanhoEspacamentoLargura, tamanhoEspacamentoAltura);
    }

    public int calcularTamanhoFonteTextoH3(int larguraPainelAcesso, int alturaPainelAcesso){
        int referencia = 26;
        int tamanhoFonteLargura = (int)((float) referencia / 451 * larguraPainelAcesso);
        int tamanhoFonteAltura = (int)((float) referencia / 433 * alturaPainelAcesso);
        return Math.min(tamanhoFonteLargura, tamanhoFonteAltura);
    }

    public int calcularEspacamentoH3(int larguraPainelAcesso, int alturaPainelAcesso){
        int referencia = 20;
        int tamanhoEspacamentoLargura = (int)((float) referencia / 451 * larguraPainelAcesso);
        int tamanhoEspacamentoAltura = (int)((float) referencia / 433 * alturaPainelAcesso);
        return Math.min(tamanhoEspacamentoLargura, tamanhoEspacamentoAltura);
    }

    public int calcularTamanhoTextoAcessoIncorreto(int larguraCaixaTexto, int alturaCaixaTexto){
        int referencia = 19;
        int tamanhoFonteLargura = (int)((float) referencia / 236 * larguraCaixaTexto);
        int tamanhoFonteAltura = (int)((float) referencia / 40 * alturaCaixaTexto);
        return Math.min(tamanhoFonteLargura, tamanhoFonteAltura);
    }

    public int calcularTamanhoTextoCaixa(int larguraCaixaTexto, int alturaCaixaTexto){
        int referencia = 20;
        int tamanhoFonteLargura = (int)((float) referencia / 236 * larguraCaixaTexto);
        int tamanhoFonteAltura = (int)((float) referencia / 40 * alturaCaixaTexto);
        return Math.min(tamanhoFonteLargura, tamanhoFonteAltura);
    }

    public int calcularEspacamento(int larguraPainelAcesso, int alturaPainelAcesso){
        int referencia = 10;
        int tamanhoEspacamentoLargura = (int)((float) referencia / 451 * larguraPainelAcesso);
        int tamanhoEspacamentoAltura = (int)((float) referencia / 433 * alturaPainelAcesso);
        return Math.min(tamanhoEspacamentoLargura, tamanhoEspacamentoAltura);
    }

    public int calcularTamanhoTextoCadastro(int larguraCaixaTexto, int alturaCaixaTexto){
        int referencia = 17;
        int tamanhoFonteLargura = (int)((float) referencia / 236 * larguraCaixaTexto);
        int tamanhoFonteAltura = (int)((float) referencia / 40 * alturaCaixaTexto);
        return Math.min(tamanhoFonteLargura, tamanhoFonteAltura);
    }

    public int calcularTamanhoBordaInvisivel(int larguraPainelDado, int alturaPainelDado){
        int referencia = 50;
        int tamanhoFonteLargura = (int)((float) referencia / 451 * larguraPainelDado);
        int tamanhoFonteAltura = (int)((float) referencia / 433 * alturaPainelDado);
        return Math.min(tamanhoFonteLargura, tamanhoFonteAltura);
    }

    // Gets & Sets //
    public int getTamanhoLarguraTelaAcesso() {
        return tamanhoLarguraTelaAcesso;
    }

    public int getTamanhoAlturaTelaAcesso() {
        return tamanhoAlturaTelaAcesso;
    }

    public int getTamanhoAlturaCabecalhoAcesso() {
        return tamanhoAlturaCabecalhoAcesso;
    }

    public int getTamanhoLarguraPainelBaixoAcesso() {
        return tamanhoLarguraPainelBaixoAcesso;
    }

    public int getTamanhoLarguraPainelBaixoDoisDado() {
        return tamanhoLarguraPainelBaixoDoisDado;
    }

    public int getTamanhoAlturaPainelBaixoAcesso() {
        return tamanhoAlturaPainelBaixoAcesso;
    }

    public int getTamanhoLarguraCaixaDeTexto() {
        return tamanhoLarguraCaixaDeTexto;
    }

    public int getTamanhoAlturaCaixaDeTexto() {
        return tamanhoAlturaCaixaDeTexto;
    }

    public int getTamanhoLarguraImagemDado() {
        return tamanhoLarguraImagemDado;
    }

    public int getTamanhoAlturaImagemDado() {
        return tamanhoAlturaImagemDado;
    }

    public int getTamanhoLarguraTelaCadastro() {
        return tamanhoLarguraTelaCadastro;
    }

    public int getTamanhoAlturaTelaCadastro() {
        return tamanhoAlturaTelaCadastro;
    }

    public int getTamanhoAlturaPainelCabecalhoCadastro() {
        return tamanhoAlturaPainelCabecalhoCadastro;
    }

    public int getTamanhoAlturaPainelDadosCadastro() {
        return tamanhoAlturaPainelDadosCadastro;
    }

    public int getTamanhoCaixaDeTextoCodigo() {
        return tamanhoCaixaDeTextoCodigo;
    }

    public int getTamanhoLarguraTelaTotal() {
        return tamanhoLarguraTelaTotal;
    }

    public int getTamanhoAlturaTelaTotal() {
        return tamanhoAlturaTelaTotal;
    }

    public int getTamanhoAlturaCabecalhoMesas() {
        return tamanhoAlturaCabecalhoMesas;
    }

    public int getTamanhoLarguraPainelMesas() {return tamanhoLarguraPainelMesas;}

    public int getTamanhoAlturaGeralPainelMesas() {
        return tamanhoAlturaGeralPainelMesas;
    }

    public int getTamanhoAlturaPainelMesasUm() {
        return tamanhoAlturaPainelMesasUm;
    }

    public int getTamanhoAlturaPainelMesasDois() {
        return tamanhoAlturaPainelMesasDois;
    }

    public int getTamanhoAlturaPainelMesasTres() {
        return tamanhoAlturaPainelMesasTres;
    }

    public int getTamanhoAlturaPainelMesasQuatro() {
        return tamanhoAlturaPainelMesasQuatro;
    }

    public int getTamanhoAlturaPainelMesasCinco() {
        return tamanhoAlturaPainelMesasCinco;
    }

    public int getTamanhoAlturaPainelCabecalhoInformacoes() {
        return tamanhoAlturaPainelCabecalhoInformacoes;
    }

    public int getTamanhoLarguraPainelInformacoes() {
        return tamanhoLarguraPainelInformacoes;
    }

    public int getTamanhoAlturaPainelInformacoes() {
        return tamanhoAlturaPainelInformacoes;
    }

    public int getTamanhoAlturaPainelBotaoAcessarJogo() {return tamanhoAlturaPainelBotaoAcessarJogo;}

    public int getTamanhoEspacoBotoesMesas() {return tamanhoEspacoBotoesMesas;}

    public int getTamanhoLarguraBotaoCabecalhoMesas() {
        return tamanhoLarguraBotaoCabecalhoMesas;
    }

    public int getDistanciaLargura() {
        return distanciaLargura;
    }

    public int getDistanciaAltura() {
        return distanciaAltura;
    }
}
