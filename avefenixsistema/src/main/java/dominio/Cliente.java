package dominio;

public class Cliente {

    private int id;
    private String dni;
    private String nombre;
    private String contacto;

    public Cliente(String dni, String nombre, String contacto) {
        this.dni = dni;
        this.nombre = nombre;
        this.contacto = contacto;
    }

    public Cliente(int id, String dni, String nombre, String contacto) {
        this.id = id;
        this.dni = dni;
        this.nombre = nombre;
        this.contacto = contacto;
    }

    public int getId() { return id; }
    public String getDni() { return dni; }
    public String getNombre() { return nombre; }
    public String getContacto() { return contacto; }

    public void setId(int id) { this.id = id; }
    
    public void setDni(String dni) { this.dni = dni; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setContacto(String contacto) { this.contacto = contacto; }

}


