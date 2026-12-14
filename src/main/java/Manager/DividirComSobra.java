package Manager;

public class DividirComSobra {

    private int[] resultado;

    public DividirComSobra(){
    }

    public void dividirComSobra(int total, int partes) {
        resultado = new int[partes];
        int base = total / partes;
        int sobra = total % partes;

        for (int i = 0; i < partes; i++) {
            resultado[i] = base + (i < sobra ? 1 : 0);
        }
    }

    public int[] getResultado() {
        return resultado;
    }
}
