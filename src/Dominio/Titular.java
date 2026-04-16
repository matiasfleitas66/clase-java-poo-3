package Dominio;

public class Titular
{
    private String dni;
    private String nombre;
    private String apellido;
    private String telefono;
    private String mail;

    public String getDni() { return this.dni; }
    public void setDni(String valor) { this.dni = valor; }    
    public String getNombre() { return this.nombre; }
    public void setNombre(String valor) { this.nombre = valor; }    
    public String getApellido() { return this.apellido; }
    public void setApellido(String valor) { this.apellido = valor; }    
    public String getTelefono() { return this.telefono; }
    public void setTelefono(String valor) { this.telefono = valor; }    
    public String getMail() { return this.mail; }
    public void setMail(String valor) { this.mail = valor; }

    public Titular(String dni, String nombre, String apellido, String telefono, String mail)
    {
        this.dni = dni;
        this.nombre = nombre;
        this.apellido = apellido;
        this.telefono = telefono;
        this.mail = mail;
    }
}
