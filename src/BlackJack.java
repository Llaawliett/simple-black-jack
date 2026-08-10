import java.util.Scanner;

public class BlackJack {
    private final Scanner scanner;

    public BlackJack() {
        this.scanner = new Scanner(System.in);
    }

    public void play() {
        System.out.println("Добро пожаловать в БлэкДжек!");

        CardDeck deck = new CardDeck();
        Player player = new Player("Игрок");
        Player dealer = new Player("Дилер");

        player.takeCard(deck.drawCard());
        player.takeCard(deck.drawCard());

        dealer.takeCard(deck.drawCard());
        dealer.takeCard(deck.drawCard());

        player.printHand(false);
        dealer.printHand(true);
        System.out.println("-------------------------------------------");

        boolean playerBust = false;
        while (true){
            int playerScore = player.getScore();

            if (playerScore == 21){
                System.out.println("У вас Блэкджек (21 очко)!");
                break;
            } else if (playerScore > 21){
                System.out.println("Перебор! У вас " + playerScore + " очков. Вы проиграли!");
                playerBust = true;
                break;
            }
            System.out.println("Хотите взять еще карту? (1 - Взять / 0 - Сбросить/Хватит): ");
            String choice = scanner.nextLine().trim();

            if (choice.equals("1")){
                Card newCard = deck.drawCard();
                player.takeCard(newCard);
                System.out.println("Вы вытянули: " + newCard);
                player.printHand(false);
                System.out.println("------------------------------------------");
            } else if (choice.equals("0")){
                System.out.println("Вы решили остановиться.");
                break;
            } else {
                System.out.println("Неверный ввод, введите 1 или 0.");
            }
        }
        if (playerBust){
            return;
        }

        System.out.println("==========================================");
        System.out.println("Время раскрыть карты дилера...");
        dealer.printHand(false);

        while (dealer.getScore() < 17){
            Card newCard = deck.drawCard();
            dealer.takeCard(newCard);
            System.out.println("Дилер берет карту: " + newCard);
            dealer.printHand(false);
        }

        int playerScore = player.getScore();
        int dealerScore = dealer.getScore();

        System.out.println("=============================================");
        System.out.println("Итоги игры: ");
        System.out.println("Игрок: " + playerScore + " очков");
        System.out.println("Дилер: " + dealerScore + " очков");
        System.out.println("---------------------------------------------");

        if (dealerScore > 21) {
            System.out.println("У дилера перебор! Вы выиграли!");
        } else if (playerScore > dealerScore){
            System.out.println("Вы выиграли! Ваши карты ближе к 21.");
        } else if (dealerScore > playerScore){
            System.out.println("Дилер выиграл! У дилера больше очков.");
        } else {
            System.out.println("Ничья! Очки равны.");
        }
    }
}
