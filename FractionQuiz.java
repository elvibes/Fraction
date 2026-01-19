import java.util.Scanner;

public class FractionQuiz {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String x = "";
        int randOperator;

        boolean quit = false;
        int correct = 0;
        int total = 0;

        System.out.println("Let the Fraction Quiz Begin. Answers should be in lowest terms. Good luck!");

        while (quit == false) {
            System.out.println();
            Fraction a = new Fraction();
            Fraction b = new Fraction();
            Fraction rightAns = new Fraction();

            randOperator = (int)(Math.random()*4+1);

            if (randOperator == 1) {
                x = "+";
                rightAns = Fraction.add(a, b);
            } else if (randOperator == 2) {
                x = "-";
                rightAns = Fraction.subtract(a, b);
            } else if (randOperator == 3) {
                x = "*";
                rightAns = Fraction.multiply(a, b);
            } else {
                x = "/";
                rightAns = Fraction.divide(a, b);
            }

            System.out.print(a + " " + x + " " + b + " = ");
            String user = in.nextLine();

            if (user.equals("quit")) {
                quit = true;
            } else {
                Fraction userA = new Fraction(user);
                if (userA.equal(rightAns)) {
                    System.out.println("Correct!");
                    correct++;
                    total++;
                } else {
                    System.out.println("Wrong, the answer was " + rightAns);
                    total++;
                }
            }
        }

        int score = (int)Math.round(((double)correct/total)*100);

        System.out.println("Your win/loss ratio was " +correct+ "/" +total+ ", for a score of " +score+ " percent!");
    }
}