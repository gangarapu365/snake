import java.util.Scanner;

public class SnakeGame {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int score = 0;

        System.out.println("Welcome to Simple Snake Game!");
        System.out.println("Press w/a/s/d to move. Press q to quit.");

        while (true) {
            System.out.print("Enter move: ");
            String move = scanner.nextLine();

            if (move.equals("q")) {
                break;
            }

            if (move.equals("w") || move.equals("a") || move.equals("s") || move.equals("d")) {
                score++;
                System.out.println("Moved! Score: " + score);
            } else {
                System.out.println("Invalid move!");
            }
        }

        System.out.println("Game Over! Final Score: " + score);
        scanner.close();
    }
}