import java.util.Scanner;

public class GameConsole {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        while (true) {
            Player player1 = new Player(args[0]);
            Player player2 = new Player(args[1]);

            System.out.printf("Welcome, %s and %s!\n", player1.getName(), player2.getName());
            System.out.println("The game begins.\n");

            boolean randomDeal = false;
            boolean externalDeck = false;

            switch (args.length) {
                case 3:
                    randomDeal = args[2].equalsIgnoreCase("random");
                    externalDeck = args[2].equalsIgnoreCase("newCards");
                    break;
                case 4:
                    randomDeal = args[2].equalsIgnoreCase("random") || args[3].equalsIgnoreCase("random");
                    externalDeck = args[2].equalsIgnoreCase("newCards") || args[3].equalsIgnoreCase("newCards");
            }

            GameMaster game = new GameMaster(player1, player2, randomDeal, externalDeck);

            // Deal each player 5 cards (10 total)
            for (int i = 0; i < 10; i++) {
                System.out.println(game.dealCard());
            }

            while (!game.hasWinner()) {
                System.out.print("Attack or Swap? ");
                String action = input.nextLine();

                // bonus
                System.out.println(game.play(action.toLowerCase()) + "\n");
            }

            System.out.println(game.gameReport());

            System.out.print("\nEnter anything to start a new game, or type 'quit' to exit: ");
            String action = input.nextLine();

            if (action.equalsIgnoreCase("quit"))
                break;

            System.out.println();
        }
    }
}
