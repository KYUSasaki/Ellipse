package Manager;

import Pages.PaginaCadastro;
import Pages.PaginaLogin;
import Graphics.*;
import org.mindrot.jbcrypt.BCrypt;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import java.util.Objects;

public class Verificacoes {

    private final GerenciarClasses gerenciarClasses;
    private DefinirTamanhoComponentes definirTamanhoComponentes;

    public Verificacoes(GerenciarClasses gerenciarClasses){
        this.gerenciarClasses = gerenciarClasses;
    }
    private PaginaLogin paginaLogin;

    private String usuario;

    public void iniciarVerificacoes(){
        paginaLogin = gerenciarClasses.getPaginaLogin();
        definirTamanhoComponentes = gerenciarClasses.getDefinirTamanhoComponentes();
    }

    public boolean verificarUsuario(String nomeUsuario, CaixaDeTexto caixaDeTextoUsuario, CaixaDeSenha caixaDeSenha, Texto aviso){
        String sql = "SELECT 1 FROM usuarios WHERE usuario = ? LIMIT 1";

        if (caixaDeTextoUsuario.getJt().getText().isEmpty() ||
                caixaDeSenha.getJpf().getText().isEmpty() ||
                caixaDeTextoUsuario.getJt().getText().equals("Usuário") ||
        caixaDeSenha.getJpf().getText().equals("Senha")){
            aviso.getJl().setText("Preencha todas as informações para continuar");
            aviso.setColor(Color.decode("#AF3E3E"));
        }
        else{
            try{
                try (Connection connection = ConexaoBanco.conectar();
                     PreparedStatement statement = connection.prepareStatement(sql)){
                    statement.setString(1, nomeUsuario);
                    try (ResultSet rs = statement.executeQuery()){
                        if (rs.next()){
                            return true;
                        } else {
                            aviso.getJl().setText("Usuário Incorreto!");
                            aviso.setColor(Color.decode("#AF3E3E"));
                            return false;
                        }
                    } catch (SQLException e) {
                        e.printStackTrace();
                        return false;
                    }
                }
            } catch (Exception e) {
                aviso.setColor(Color.decode("#AF3E3E"));
                throw new RuntimeException(e);
            }
        }
        return false;
    }

    public boolean verificarSenha(String usuario, String senha) throws Exception {
        String sql = "SELECT senha FROM usuarios WHERE usuario = ?";
        try (Connection conn = ConexaoBanco.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, usuario);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    String hash = rs.getString("senha");
                    if (BCrypt.checkpw(senha, hash)){
                        paginaLogin.getTextoAcessoIncorreto().setColor(Color.decode("#D6D2FF"));
                        return true;
                    } else{
                        System.out.println(paginaLogin.getErros());
                        switch (paginaLogin.getErros()){
                            case 1:
                                paginaLogin.getTextoAcessoIncorreto().getJl().setText("Senha Incorreta!");
                                paginaLogin.getTextoAcessoIncorreto().setColor(Color.decode("#AF3E3E"));
                                break;
                            case 2:
                                paginaLogin.getTextoAcessoIncorreto().getJl().setText("Senha Incorreta! " + "(" + paginaLogin.getErros() + ")");
                                break;
                            case 3:
                                paginaLogin.getTextoAcessoIncorreto().getJl().setText("O próximo erro de senha bloqueará a conta.");
                                break;
                            case 4:
                                gerenciarClasses.getPaginaCarregamento().removerComponentes();
                                gerenciarClasses.getPaginaCarregamento().criarPainel(definirTamanhoComponentes.getTamanhoLarguraTelaAcesso(),
                                        definirTamanhoComponentes.getTamanhoAlturaTelaAcesso());
                                gerenciarClasses.getPaginaCarregamento().carregamento();
                                gerenciarClasses.getPaginaCarregamento().carregamentoSemRedimensionamento(() -> gerenciarClasses.getPaginaCarregamento().removerCarregamento(
                                        gerenciarClasses.getPaginaRedefinirSenha()::criarPagina));
                        }
                        paginaLogin.setErros(paginaLogin.getErros() + 1);
                    }
                }
            }
        }
        return false;
    }

    public boolean verificarConfirmacaoDeSenha(CaixaDeSenha caixaDeSenha, CaixaDeSenha caixaDeConfirmarSenha, Texto aviso){

        String senha = caixaDeSenha.getJpf().getText();
        String confirmarSenha = caixaDeConfirmarSenha.getJpf().getText();

        if (!senha.isEmpty() && !confirmarSenha.isEmpty()){
            if (!confirmarSenha.equals("Confirmar_senha")){
                if (confirmarSenha.length() >= senha.length() && !confirmarSenha.equals(senha)) {
                    aviso.setColor(Color.decode("#AF3E3E"));
                    aviso.getJl().setText("As senhas digitadas não são iguais");
                    return false;
                }
            }

            if (confirmarSenha.equals(senha)) {
                aviso.setColor(Color.decode("#D6D2FF"));
                return true;
            }
        }
        return false;
    }

    public boolean verificarCamposVazios(){
        PaginaCadastro paginaCadastro = gerenciarClasses.getPaginaCadastro();
        if (!paginaCadastro.getCaixaUsuario().getJt().getText().isEmpty() && !paginaCadastro.getCaixaEMail().getJt().getText().isEmpty() &&
                !paginaCadastro.getCaixaDeSenha().getJpf().getText().isEmpty() && !paginaCadastro.getCaixaDeConfirmarSenha().getJpf().getText().isEmpty()){
            paginaCadastro.getTextoAviso().setColor(Color.decode("#D6D2FF"));
            if (!paginaCadastro.getCaixaUsuario().getJt().getText().equals("Usuário") && !paginaCadastro.getCaixaEMail().getJt().getText().equals("E-mail") &&
            !paginaCadastro.getCaixaDeSenha().getJpf().getText().equals("Senha") &&
                    !paginaCadastro.getCaixaDeConfirmarSenha().getJpf().getText().equals("Confirmar_senha")){
                return true;
            } else {
                paginaCadastro.getTextoAviso().setColor(Color.decode("#AF3E3E"));
                paginaCadastro.getTextoAviso().getJl().setText("Preencha todos os campos para continuar");
                return false;
            }
        }
        paginaCadastro.getTextoAviso().setColor(Color.decode("#AF3E3E"));
        paginaCadastro.getTextoAviso().getJl().setText("Preencha todos os campos para continuar");
        return false;
    }

    public boolean verificarEmail(CaixaDeTexto email, Texto aviso){
        String regexEmail = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}(\\.[a-zA-Z]{2,})?$";
        if (!email.getJt().getText().matches(regexEmail)){
            if (!Objects.equals(email.getJt().getText(), "E-mail")){
                if (!email.getJt().getText().isEmpty()){
                    aviso.setColor(Color.decode("#AF3E3E"));
                    aviso.getJl().setText("Preencha um e-mail válido");
                    return false;
                }
            }
        }

        if (email.getJt().getText().matches(regexEmail)){
            aviso.setColor(Color.decode("#D6D2FF"));
            return true;
        }
        return false;
    }

    public boolean verificarExistenciaEmail(String email, CaixaDeTexto caixaDeTextoEmail, Texto aviso){
        String sql = "SELECT * FROM usuarios WHERE email = ?";

        if (caixaDeTextoEmail.getJt().getText().isEmpty()){
            aviso.getJl().setText("Preencha seu e-mail");
            aviso.setColor(Color.decode("#AF3E3E"));
        }
        else{
            try{
                try (Connection connection = ConexaoBanco.conectar();
                     PreparedStatement statement = connection.prepareStatement(sql)){
                    statement.setString(1, email);
                    try (ResultSet rs = statement.executeQuery()){
                        if (rs.next()){
                            usuario = rs.getString(2);
                            return true;
                        } else {
                            aviso.getJl().setText("E-mail não cadastrado");
                            aviso.setColor(Color.decode("#AF3E3E"));
                            return false;
                        }
                    } catch (SQLException e) {
                        e.printStackTrace();
                        return false;
                    }
                }
            } catch (Exception e) {
                aviso.setColor(Color.decode("#AF3E3E"));
                throw new RuntimeException(e);
            }
        }
        return false;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }
}
