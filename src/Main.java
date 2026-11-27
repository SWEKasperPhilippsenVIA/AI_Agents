public class Main {
    public static void main(String[] args) {
        CardCollection collection = new CardCollection();
        collection.add(new PokemonCard("Lugia"));
        collection.add(new PokemonCard("Ho-Oh"));
        collection.add(new PokemonCard("Shining Magikarp"));
        check(collection, "Lugia", 1, "Lugia");
        check(collection, "  lUG  ", 1, "Lugia");
        check(collection, "   ", 0, "");
        check(collection, null, 0, "");
        check(collection, "Pikachu", 0, "");
        check(collection, "i", 2, "Lugia");
        System.out.println("All checks passed; collection size = " + collection.size());
    }
    private static void check(CardCollection c, String query, int expected, String first) {
        var result = c.searchByName(query);
        if (result.size() != expected || c.size() != 3 ||
            (expected > 0 && !result.get(0).getName().equals(first))) {
            throw new AssertionError("Failed: " + query);
        }
        System.out.println("PASS [" + query + "] matches=" + result.size()
            + ", collection=" + c.size());
    }
}
