package util;

public class BufferEventospruebas {

    private final String[] eventos;
    private int indice = 0;
    private boolean lleno = false;

    public BufferEventospruebas(int tamaño) {
        this.eventos = new String[tamaño];
    }

    public void agregar(String evento) {
        eventos[indice] = evento;
        indice = (indice + 1) % eventos.length;
        if (indice == 0) lleno = true;
    }

    public String[] obtenerSnapshot() {
        String[] copia = new String[eventos.length];
        if (!lleno) {
            System.arraycopy(eventos, 0, copia, 0, indice);
        } else {
            // ordenar circularmente
            int pos = 0;
            for (int i = indice; i < eventos.length; i++) {
                copia[pos++] = eventos[i];
            }
            for (int i = 0; i < indice; i++) {
                copia[pos++] = eventos[i];
            }
        }
        return copia;
    }
}
