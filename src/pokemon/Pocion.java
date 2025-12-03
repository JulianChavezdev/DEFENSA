package pokemon;

//ATRIBUTOS pocion
public class Pocion {
    private int puntosRestaurados;
    private double precio;

    public Pocion(int puntosRestaurados, double precio) {
        this.puntosRestaurados = puntosRestaurados;
        this.precio = precio;
    }

    public Pocion() {
    }

    public int getPuntosRestaurados() {
        return puntosRestaurados;
    }

    public void setPuntosRestaurados(int puntosRestaurados) {
        this.puntosRestaurados = puntosRestaurados;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }
    //este metodo es similar al de atacar, pero al reves, le decimos a que pokemon queremos curar y cuanto, en funcion de los puntos que restaurados.
    public void curar(Pokemon objetivo) {
        objetivo.puntosSalud += this.puntosRestaurados;
    }

    //Este metodo es para que me de el precio cin el impuesto agregado a la pocion.
    public double getPrecioConImpuesto(double impuesto){
        return this.precio + (this.precio* impuesto)/100;
    }

    //STRING POCION
    @Override
    public String toString() {
        return "pocion: " +this.precio+ " Pokedólares";
    }
}
