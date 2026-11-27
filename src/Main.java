public class Main {
    public static void main(String[] args) {
        CardCollection collection = new CardCollection();
        collection.add(new PokemonCard("Lugia"));
        collection.add(new PokemonCard("Ho-Oh"));
        collection.add(new PokemonCard("Shining Magikarp"));
        System.out.println("Cards: " + collection.size());
    }
}
