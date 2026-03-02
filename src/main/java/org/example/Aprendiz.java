package org.example;

public class Aprendiz {

    private String nombre;
    private int edad;
    private String documento;
    private String correo;

    public Aprendiz() {}

    public Aprendiz(String nombre, int edad, String documento, String correo) {
        this.nombre = nombre;
        this.documento = documento;
        setCorreo(correo);
        setEdad(edad);
    }

    public String getNombre() { return nombre; }
    public int getEdad() { return edad; }
    public String getDocumento() { return documento; }
    public String getCorreo() { return correo; }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setEdad(int edad) {
        if (edad <0) {
            throw new IllegalArgumentException("La edad no puede ser negativa.");
        }
        this.edad = edad;
    }

    public void setDocumento(String documento) {
        this.documento = documento;
    }

    public void setCorreo(String correo) {
        if (correo == null || !correo.contains("@")) {
            throw new IllegalArgumentException("Correo inválido. Debe contener '@'.");
        }
        this.correo = correo;
    }

    public String presentarse() {
        return "Aprendiz{" +
                "nombre='" + nombre + '\'' +
                ", edad='" + edad + '\'' +
                ", documento='" + documento + '\'' +
                ", correo=" + correo +
                '}';
    }
}
