public class Player {
    private final String name;
    private final Card[] hand;
    private int cardCount;

    public Player(String name){
        this.name = name;
        this.hand = new Card[10];
        this.cardCount = 0;
    }

    public void takeCard(Card card){
        if (card != null && cardCount < hand.length){
            hand[cardCount++] = card;
        }
    }

    public int getScore(){
        int score = 0;
        int aces = 0;

        for (int i = 0; i < cardCount; i++){
            score += hand[i].getValue();
            if (hand[i].getRank().equals("Туз")){
                aces++;
            }
        }

        while (score > 21 && aces > 0){
            score -= 10;
            aces--;
        }
        return score;
    }

    public void printHand(boolean hideSecondCard){
        if (hideSecondCard && cardCount >= 2){
            System.out.println(name + ": [" + hand[0] + ", ???]");
        } else {
            StringBuilder stringBuilder = new StringBuilder();
            for (int i = 0; i < cardCount; i++){
                stringBuilder.append(hand[i]);
                if (i < cardCount - 1) stringBuilder.append(", ");
            }
            System.out.println(name + ": " + stringBuilder + " | (Очки: " + getScore() + ")");
        }
    }
}
