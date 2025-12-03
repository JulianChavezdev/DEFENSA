import personas.Entrenador;
import personas.LiderGimnasio;
import pokemon.Pocion;
import pokemon.Pokemon;

void main() {
    //Creamos los pokemon
    Pokemon pokemon1 = new Pokemon("Pikachu", 24, 95, 40, Pokemon.Tipo.NORMAL);
    Pokemon pokemon2 = new Pokemon("Bulbasaur", 16, 130, 15, Pokemon.Tipo.PLANTA);
    Pokemon pokemon3 = new Pokemon("Charizard", 39, 85 , 45, Pokemon.Tipo.FUEGO);
    Pokemon pokemon4 = new Pokemon("SQUIRTLE", 12, 120, 20, Pokemon.Tipo.AGUA);
//IMPRIMIMOS
    System.out.println(pokemon1.toString()+ " " + pokemon2.toString()+ " " + pokemon3.toString()+ " " + pokemon4.toString());
//ATACAMOS POKEMON
    pokemon1.atacar(pokemon2);
    pokemon3.atacar(pokemon4);
    System.out.println(pokemon2.getPuntosSalud()+ " " + pokemon4.getPuntosSalud());
//CURAMOS POKEMON
    Pocion pocion1 = new Pocion(30, 10);
    pocion1.curar( pokemon2);
    System.out.println(pokemon2.getPuntosSalud());
//CREAMOS POKEMON
     Entrenador entrenador1 = new Entrenador("Ash Ketchum" , 11, pokemon1, 1 , Entrenador.Clase.CAZABICHOS);
     Entrenador entrenador2 = new Entrenador("Terry ", 19, pokemon4, 6 , Entrenador.Clase.PESCADOR);
//IMPRIMIMOS STRING ENTRENADOR
    System.out.println(entrenador1.toString() + " " + entrenador2.toString());
//CREAMOS LIDER GIMNASIO E IMPRIMIMOS
    LiderGimnasio liderGimnasio = new LiderGimnasio("Julian",24 , pokemon3, 3, "paleta", "sevilla", true);
    System.out.println(liderGimnasio.toString());
//TESTING METODOS
    System.out.println(liderGimnasio.getPokemonFavorito());
    System.out.println(pocion1.getPrecioConImpuesto(21));


}