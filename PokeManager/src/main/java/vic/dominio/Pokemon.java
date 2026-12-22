package vic.dominio;

import vic.aplicacion.*;
import vic.infraestructura.*;
import vic.presentacion.*;

public class Pokemon {

    private String codigo;
    private String nombre;
    private String tipo;
    private int nivel;
    private int ataque;

    public Pokemon() {
    }

    public Pokemon(String codigo, String nombre,
                   String tipo, int nivel, int ataque) {

        this.codigo = codigo;
        this.nombre = nombre;
        this.tipo = tipo;
        this.nivel = nivel;
        this.ataque = ataque;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public int getNivel() {
        return nivel;
    }

    public void setNivel(int nivel) {
        this.nivel = nivel;
    }

    public int getAtaque() {
        return ataque;
    }

    public void setAtaque(int ataque) {
        this.ataque = ataque;
    }

    // Metodos para la herencia

    public void mostrarDatos() {
        System.out.println("Codigo: " + codigo);
        System.out.println("Nombre: " + nombre);
        System.out.println("Tipo: " + tipo);
        System.out.println("Nivel: " + nivel);
        System.out.println("Ataque: " + ataque);
    }

    public void atacar() {
        System.out.println(nombre + " realiza un ataque.");
    }

    @Override
    public String toString() {
        return codigo + " | " +
               nombre + " | " +
               tipo + " | Nivel: " +
               nivel + " | Ataque: " +
               ataque;
    }
}