package Manager;

import jakarta.mail.*;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;

import java.util.Properties;

public class VerificarEmail {

    private final GerenciarClasses gerenciarClasses;

    private String codigo;

    public VerificarEmail(GerenciarClasses gerenciarClasses){
        this.gerenciarClasses = gerenciarClasses;
    }

    public void
    iniciarProcesso(String email, String usuario){
        try {
            codigo = gerarCodigo();
            String smtpHost = "smtp.gmail.com";
            int smtpPort = 587;
            String user = System.getenv("SMTP_USER");
            String pass = System.getenv("SMTP_PASS");
            String de = user;
            String para = email;
            String assunto = "Código de verificação";

            enviarEmailCodigo(smtpHost, smtpPort, user, pass, de, para, assunto, codigo, usuario);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static String gerarCodigo(){
        java.security.SecureRandom aleatorio = new java.security.SecureRandom();
        int codigo = aleatorio.nextInt(1_000_000);
        return String.format("%06d", codigo);
    }

    public void enviarEmailCodigo(String smtpHost, int smtpPort, String user, String pass,
                                         String de, String para, String assunto, String codigo, String usuario) throws MessagingException {
        System.out.println("E-mail enviado!");
        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", smtpHost);
        props.put("mail.smtp.port", String.valueOf(smtpPort));

        Session session = Session.getInstance(props, new Authenticator() {
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(user, pass);
            }
        });

        Message message = new MimeMessage(session);
        message.setFrom(new InternetAddress(de));
        message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(para));
        message.setSubject(assunto);
        int tempoTotal = gerenciarClasses.getPaginaCodigo().getTempoSegundos()[0];
        String tempo;
        if (tempoTotal >= 60) {
            int minutos = tempoTotal / 60;
            tempo = minutos + (minutos == 1 ? " minuto" : " minutos");
        } else {
            tempo = tempoTotal + (tempoTotal == 1 ? " segundo" : " segundos");
        }

        String texto = String.format(
                "Usuário: %s\n\nSeu código de verificação é: %s\n\nEsse código expira em %s.",
                usuario, codigo, tempo
        );
        message.setText(texto);

        Transport.send(message);
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }
}
