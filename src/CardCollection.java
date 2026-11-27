import java.util.ArrayList;
public class CardCollection {
    private final ArrayList<PokemonCard> cards = new ArrayList<>();
    public void add(PokemonCard card) { cards.add(card); }
    public int size() { return cards.size(); }
}
