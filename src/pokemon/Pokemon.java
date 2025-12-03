package pokemon;

import java.security.PrivateKey;
//ATRIBUTOS POKEMON
public class Pokemon {
    private String nombre;
    private int nivel;
    protected int puntosSalud;
    private int ataque;
    public enum Tipo {NORMAL, FUEGO, AGUA, PLANTA, SINIESTRO, PSIQUICO}
    private Tipo tipo;

    public Pokemon(String nombre, int nivel, int puntosSalud, int ataque, Tipo tipo) {
        this.nombre = nombre;
        this.nivel = nivel;
        this.puntosSalud = puntosSalud;
        this.ataque = ataque;
        this.tipo = tipo;
    }

    public Pokemon() {
    }

    public Pokemon(String nombre, int nivel, int puntosSalud, int ataque) {
        this.nombre = nombre;
        this.nivel = nivel;
        this.puntosSalud = puntosSalud;
        this.ataque = ataque;
        this.tipo = Tipo.NORMAL;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getNivel() {
        return nivel;
    }

    public void setNivel(int nivel) {
        this.nivel = nivel;
    }

    public int getPuntosSalud() {
        return puntosSalud;
    }

    public void setPuntosSalud(int puntosSalud) {
        this.puntosSalud = puntosSalud;
    }

    public int getAtaque() {
        return ataque;
    }

    public void setAtaque(int ataque) {
        this.ataque = ataque;
    }

    public Tipo getTipo() {
        return tipo;
    }

    public void setTipo(Tipo tipo) {
        this.tipo = tipo;
    }
    //Con este metodo le pedimos que nos devuelva true si la salud es menor que 0
    public boolean debilitado() {
    return puntosSalud <= 0;
    }
    //Con este metodo le pedimos que al atacar a otro pokemon, nos reste de vida al pokemon B lo que el A ataca.
    public void atacar(Pokemon objetivo) {
       objetivo.puntosSalud -= this.ataque;
    }
    //STRING POKEMON
    @Override
    public String toString() {
        return this.nombre+" (nivel "+this.nivel+")";
    }

}
