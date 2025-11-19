package util;

public class BufferEventos {

    private final String[] buffer;
    private int index = 0;

    public BufferEventos(int size) {
        buffer = new String[size];
    }

    public void agregar(String e) {
        buffer[index] = e;
        index = (index + 1) % buffer.length;
    }

    public String[] obtenerSnapshot() {
        return buffer.clone();
    }
}