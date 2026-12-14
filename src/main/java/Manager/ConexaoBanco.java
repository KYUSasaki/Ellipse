package Manager;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexaoBanco {

    private final GerenciarClasses gerenciarClasses;

    public ConexaoBanco(GerenciarClasses gerenciarClasses){
        this.gerenciarClasses = gerenciarClasses;
    }

    private static String variavel(String nome){
        String valor = System.getenv(nome);
        if (valor == null || valor.isBlank()){
            throw new IllegalStateException("Variável de ambiente não definida: " + nome);
        }
        return valor;
    }

    public static Connection conectar() throws SQLException {
        String url = "jdbc:postgresql://" + variavel("DB_HOST") + ":" + variavel("DB_PORT")
                + "/" + variavel("DB_NAME");
        return DriverManager.getConnection(url, variavel("DB_USER"), variavel("DB_PASS"));
    }
}