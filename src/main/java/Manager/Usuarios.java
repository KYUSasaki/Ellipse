package Manager;

import Graphics.*;
import org.mindrot.jbcrypt.BCrypt;

import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Locale;
import java.util.List;
import java.util.ArrayList;

public class Usuarios {
    private final GerenciarClasses gerenciarClasses;

    public Usuarios(GerenciarClasses gerenciarClasses){
        this.gerenciarClasses = gerenciarClasses;
    }

    public void cadastrarUsuarios(String nomeUsuario, String email, String senha) throws Exception{
        String usuarioAjustado = nomeUsuario.toLowerCase(Locale.ROOT).replace(" ", "");
        String emailAjustado = email.toLowerCase(Locale.ROOT).replace(" ", "");
        String senhaAjustada = senha.replace(" ", "");

        String senhaHash = BCrypt.hashpw(senhaAjustada, BCrypt.gensalt());
        String sql = "INSERT INTO usuarios (usuario, email, senha) VALUES (?, ?, ?)";
        try (Connection connection = ConexaoBanco.conectar();
             PreparedStatement statement = connection.prepareStatement(sql)){
            statement.setString(1, usuarioAjustado);
            statement.setString(2, emailAjustado);
            statement.setString(3, senhaHash);
            statement.executeUpdate();
        }
    }

    public boolean login(String nomeUsuario, String senha, CaixaDeTexto caixaDeTextoUsuario, CaixaDeSenha caixaDeSenha, Texto aviso) throws Exception{
        String nomeUsuarioAjustado = nomeUsuario.toLowerCase(Locale.ROOT);
        if (gerenciarClasses.getVerificacoes().verificarUsuario(nomeUsuarioAjustado, caixaDeTextoUsuario, caixaDeSenha, aviso)){
            if (gerenciarClasses.getVerificacoes().verificarSenha(nomeUsuarioAjustado, senha)){
                return true;
            }
        }
        return false;
    }

    public boolean modificarSenha(String email, String senha){
        String emailAjustado = email.toLowerCase(Locale.ROOT).replace(" ", "");
        String senhaAjustada = senha.replace(" ", "");
        String senhaHash = BCrypt.hashpw(senhaAjustada, BCrypt.gensalt());

        String sql = "UPDATE usuarios SET senha = ? WHERE email = ?";

        try (Connection connection = ConexaoBanco.conectar();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, senhaHash);
            statement.setString(2, emailAjustado);

            int rowsUpdated = statement.executeUpdate();

            return rowsUpdated > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public String nomeUsuario(String email){
        String sql = "SELECT * FROM usuarios WHERE email = ?";

        try{
            try (Connection connection = ConexaoBanco.conectar();
                 PreparedStatement statement = connection.prepareStatement(sql)){
                statement.setString(1, email);
                try (ResultSet rs = statement.executeQuery()){
                    if (rs.next()){
                        return rs.getString(2);
                    } else {
                        return null;
                    }
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return null;
    }

    public List<String> mesasMestre(String usuario){
        List<String> mesas = new ArrayList<>();
        String sql = "SELECT id FROM usuarios WHERE usuario = ?";
        String id = "";
        try{
            try (Connection connection = ConexaoBanco.conectar();
                 PreparedStatement statement = connection.prepareStatement(sql)){
                statement.setString(1, usuario);
                try (ResultSet rs = statement.executeQuery()){
                    if (rs.next()){
                        id = rs.getString(1);
                    }
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }

            String sql2 = "SELECT mesa_nome FROM mesas_por_usuario WHERE mestre_mesa = ?;";

            try (Connection connection = ConexaoBanco.conectar();
                 PreparedStatement statement = connection.prepareStatement(sql2)) {

                statement.setInt(1, Integer.parseInt(id));

                try (ResultSet rs = statement.executeQuery()) {
                    while (rs.next()) {
                        String mesaNome = rs.getString("mesa_nome");
                        mesas.add(mesaNome);
                    }
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
            return mesas;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
