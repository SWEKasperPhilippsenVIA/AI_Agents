import java.util.ArrayList;
import java.util.Locale;
public class CardCollection {
    private final ArrayList<PokemonCard> cards = new ArrayList<>();
    public void add(PokemonCard card) { cards.add(card); }
    public int size() { return cards.size(); }
    public ArrayList<PokemonCard> searchByName(String query) {
        ArrayList<PokemonCard> matches = new ArrayList<>();
        if (query == null || query.trim().isEmpty()) {
            return matches;
        }
        String term = query.trim().toLowerCase(Locale.ROOT);
        for (PokemonCard card : cards) {
            if (card.getName().toLowerCase(Locale.ROOT).contains(term)) {
                matches.add(card);
            }
        }
        return matches;
    }
}
