package Manager;

import javax.swing.text.AttributeSet;
import javax.swing.text.BadLocationException;
import javax.swing.text.DocumentFilter;

public class ApenasNumeros extends DocumentFilter {

    @Override
    public void insertString(FilterBypass fb, int offset, String string, AttributeSet attr) throws BadLocationException {
        if (string == null) return;

        // texto atual + novo texto não pode passar de 1 caractere
        int tamanhoAtual = fb.getDocument().getLength();
        if (tamanhoAtual + string.length() <= 1 && string.matches("\\d")) {
            super.insertString(fb, offset, string, attr);
        }
    }

    @Override
    public void replace(FilterBypass fb, int offset, int length, String text, AttributeSet attrs) throws BadLocationException {
        if (text == null) return;

        int tamanhoAtual = fb.getDocument().getLength();
        int tamanhoNovo = tamanhoAtual - length + text.length();

        // Só permite se o resultado final for 1 caractere ou menos, e for número
        if (tamanhoNovo <= 1 && text.matches("\\d")) {
            super.replace(fb, offset, length, text, attrs);
        }
    }
}
