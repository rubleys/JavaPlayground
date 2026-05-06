package basics.arrays;

public class UseOfArrayClass {
    public static void main(String[] args) {
        Pokemon[] pokemon = new Pokemon[3];
        pokemon[0] = new Pokemon("Pikachu", 25);
        pokemon[1] = new Pokemon("Bulbasaur", 1);
        pokemon[2] = new Pokemon("Charmander", 4);

        for(Pokemon p:pokemon){
            p.display();
            System.out.println();
        }
    }
}
