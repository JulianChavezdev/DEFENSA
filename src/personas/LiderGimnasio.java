package personas;

import pokemon.Pokemon;
//ATRIBUTOS LidegIMNASIO
public class LiderGimnasio extends Persona {
    private String region;
    private String ciudad;
    private boolean sinDerrotar;

    public LiderGimnasio(String nombre, int edad, Pokemon pokemonFavorito, int numPokemon, String region, String ciudad, boolean sinDerrotar) {
        super(nombre, edad, pokemonFavorito, numPokemon);
        this.region = region;
        this.ciudad = ciudad;
        this.sinDerrotar = sinDerrotar;
    }

    public LiderGimnasio(String region, String ciudad, boolean sinDerrotar) {
        this.region = region;
        this.ciudad = ciudad;
        this.sinDerrotar = sinDerrotar;
    }

    public LiderGimnasio() {
    }

    //String LIDER GIMNASIO
    @Override
    public String toString() {
        return "LIDER " +this.nombre+ ", de ciudad " +this.ciudad+ "(" +this.edad+" años)";
    }
}
