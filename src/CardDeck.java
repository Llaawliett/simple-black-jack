import java.util.Random;

public class CardDeck {
    private final Card[] cards;
    private int topIndex;

    private void shuffle(){
        Random random = new Random();
        for (int i = cards.length - 1; i > 0; i--){
            int x = random.nextInt(i + 1);
            Card temp = cards[i];
            cards[i] = cards[x];
            cards[x] = temp;

        }
    }

    public CardDeck(){
        cards = new Card[36];
        topIndex = 0;



        String[] ranks = {"6", "7", "8", "9", "10", "Валет", "Дама", "Король", "Туз"};
        String[] suits = {"♠", "♥", "♦", "♣"};
        int[] values = {6, 7, 8, 9, 10, 10, 10, 10, 11};

        int index = 0;
        for (String suit : suits){
            for (int i = 0; i < ranks.length; i++){
                cards[index++] = new Card(ranks[i], suit, values[i]);
            }
        }
        shuffle();
    }

    public Card drawCard(){
        if (topIndex < cards.length){
            return cards[topIndex++];
        }
        return null;
    }
}
