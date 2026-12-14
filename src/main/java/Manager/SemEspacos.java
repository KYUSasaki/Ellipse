package Manager;

import javax.swing.text.AttributeSet;
import javax.swing.text.BadLocationException;
import javax.swing.text.DocumentFilter;

public class SemEspacos extends DocumentFilter {

    @Override
    public void insertString(FilterBypass fb, int offset, String string, AttributeSet attr) throws BadLocationException {
        if (string == null) return;

        // Permite apenas se não houver espaços ou tabs
        if (!string.matches(".*\\s+.*")) {
            super.insertString(fb, offset, string, attr);
        }
    }

    @Override
    public void replace(FilterBypass fb, int offset, int length, String text, AttributeSet attrs) throws BadLocationException {
        if (text == null) return;

        // Permite apenas se não houver espaços ou tabs
        if (!text.matches(".*\\s+.*")) {
            super.replace(fb, offset, length, text, attrs);
        }
    }
}
