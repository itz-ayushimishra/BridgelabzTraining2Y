import java.util.Scanner;

public class CardDeck {
    public static String[] initializeDeck() {
        String[] suits = {"Hearts", "Diamonds", "Clubs", "Spades"};
        String[] ranks = {
            "2", "3", "4", "5", "6", "7", "8",
            "9", "10", "Jack", "Queen", "King", "Ace"
        };

        int numOfCards = suits.length * ranks.length;
        String[] deck = new String[numOfCards];
        int index = 0;

        for (String suit : suits) {
            for (String rank : ranks) {
                deck[index++] = rank + " of " + suit;
            }
        }

        return deck;
    }

    public static String[] shuffleDeck(String[] deck) {
        int n = deck.length;

        for (int i = 0; i < n; i++) {
            int randomCardNumber =
                    i + (int) (Math.random() * (n - i));

            String temp = deck[i];
            deck[i] = deck[randomCardNumber];
            deck[randomCardNumber] = temp;
        }

        return deck;
    }

    public static String[][] distributeCards(
            String[] deck, int numberOfCards, int players) {

        if (players <= 0 || numberOfCards <= 0
                || numberOfCards > deck.length
                || numberOfCards % players != 0) {
            return null;
        }

        int cardsPerPlayer = numberOfCards / players;
        String[][] playerCards = new String[players][cardsPerPlayer];
        int cardIndex = 0;

        for (int i = 0; i < players; i++) {
            for (int j = 0; j < cardsPerPlayer; j++) {
                playerCards[i][j] = deck[cardIndex++];
            }
        }

        return playerCards;
    }

    public static void printPlayers(String[][] playerCards) {
        if (playerCards == null) {
            System.out.println("Cards cannot be distributed equally.");
            return;
        }

        for (int i = 0; i < playerCards.length; i++) {
            System.out.println("\nPlayer " + (i + 1) + ":");

            for (String card : playerCards[i]) {
                System.out.println(card);
            }
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String[] deck = initializeDeck();
        shuffleDeck(deck);

        System.out.print("Enter number of cards to distribute: ");
        int numberOfCards = input.nextInt();

        System.out.print("Enter number of players: ");
        int players = input.nextInt();

        String[][] playerCards =
                distributeCards(deck, numberOfCards, players);

        printPlayers(playerCards);

        input.close();
    }
}
