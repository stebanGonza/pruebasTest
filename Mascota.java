package org.uniquindio.edu.co.poo.model;

public class Mascota {
    private String nombre;
    private String especie;
    private String raza;
    private byte edad;
    private String id;


    public Mascota(String nombre, String raza, String especie, Byte edad, String id) {
        this.nombre = nombre;
        this.raza = raza;
        this.edad = edad;
        this.especie = especie;
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEspecie() {
        return especie;
    }

    public void setEspecie(String especie) {
        this.especie = especie;
    }

    public String getRaza() {
        return raza;
    }

    public void setRaza(String raza) {
        this.raza = raza;
    }

    public byte getEdad() {
        return edad;
    }

    public void setEdad(byte edad) {
        this.edad = edad;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    @Override
    public String toString() {
        return "Mascota{" +
                "nombre='" + nombre + '\'' +
                ", especie='" + especie + '\'' +
                ", raza='" + raza + '\'' +
                ", edad=" + edad +
                ", id='" + id + '\'' +
                '}';
    }
}
