package Manager;

import Graphics.ChamarComponentes;
import Graphics.EstadoBotao;
import Pages.*;

import javax.swing.*;
import java.awt.*;
import java.io.IOException;

public class GerenciarClasses {

    // Classes Graphics //
    private ChamarComponentes chamarComponentes;
    private EstadoBotao estadoBotao;

    // Classes Manager //
    private ConexaoBanco conexaoBanco;
    private Usuarios usuarios;
    private Imagens imagens;
    private Fontes fontes;
    private DefinirTamanhoComponentes definirTamanhoComponentes;
    private DividirComSobra dividirComSobra;
    private Verificacoes verificacoes;
    private VerificarEmail verificarEmail;

    // Classes Pages //
    private CriarJanela criarJanela;
    private PaginaLogin paginaLogin;
    private PaginaCadastro paginaCadastro;
    private PaginaCodigo paginaCodigo;
    private PaginaRedefinirSenha paginaRedefinirSenha;
    private PaginaCarregamento paginaCarregamento;
    private PaginaTrocarSenha paginaTrocarSenha;
    private PaginaMesas paginaMesas;

    private GerenciarClasses(){
    }

    private void iniciarClasses() throws IOException, FontFormatException {
        this.conexaoBanco = new ConexaoBanco(this);
        this.verificarEmail = new VerificarEmail(this);
        this.usuarios = new Usuarios(this);
        this.verificacoes = new Verificacoes(this);
        this.dividirComSobra = new DividirComSobra();
        this.chamarComponentes = new ChamarComponentes();
        this.criarJanela = new CriarJanela(this);
        this.paginaCarregamento = new PaginaCarregamento(this);
        this.definirTamanhoComponentes = new DefinirTamanhoComponentes(this);
        this.imagens = new Imagens();
        this.fontes = new Fontes();
        this.paginaLogin = new PaginaLogin(this);
        this.paginaCadastro = new PaginaCadastro(this);
        this.paginaCodigo = new PaginaCodigo(this);
        this.paginaRedefinirSenha = new PaginaRedefinirSenha(this);
        this.paginaTrocarSenha = new PaginaTrocarSenha(this);
        this.paginaMesas = new PaginaMesas(this);
    }

    private void iniciarSistema(){
        paginaLogin.chamarJanela();
    }

    public static void main(String[] args) {
        GerenciarClasses gerenciarClasses = new GerenciarClasses();
        try{
            gerenciarClasses.iniciarClasses();
        } catch (IOException | FontFormatException e) {
            throw new RuntimeException(e);
        }
        gerenciarClasses.iniciarSistema();
    }
    public void encerrarAplicacao(){
        System.exit(0);
    }

    // Gets & Sets //
    public DividirComSobra getDividirComSobra() {
        return dividirComSobra;
    }

    public ChamarComponentes getChamarComponentes() {
        return chamarComponentes;
    }

    public CriarJanela getCriarJanela() {
        return criarJanela;
    }

    public DefinirTamanhoComponentes getDefinirTamanhoComponentes() {
        return definirTamanhoComponentes;
    }

    public Imagens getImagens() {
        return imagens;
    }

    public Fontes getFontes() {
        return fontes;
    }

    public PaginaLogin getPaginaLogin() {
        return paginaLogin;
    }

    public PaginaCadastro getPaginaCadastro() {
        return paginaCadastro;
    }

    public ConexaoBanco getConexaoBanco() {
        return conexaoBanco;
    }

    public Usuarios getUsuarios() {
        return usuarios;
    }

    public VerificarEmail getVerificarEmail() {
        return verificarEmail;
    }

    public PaginaCodigo getPaginaCodigo() {
        return paginaCodigo;
    }

    public Verificacoes getVerificacoes() {
        return verificacoes;
    }

    public PaginaRedefinirSenha getPaginaRedefinirSenha() {
        return paginaRedefinirSenha;
    }

    public PaginaCarregamento getPaginaCarregamento() {
        return paginaCarregamento;
    }

    public PaginaTrocarSenha getPaginaTrocarSenha() {
        return paginaTrocarSenha;
    }

    public PaginaMesas getPaginaMesas() {return paginaMesas;}
}
