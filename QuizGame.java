import java.util.Scanner;

public class QuizGame
{
    static Scanner input = new Scanner(System.in);

    public static void main(String[] 
        args)
    {
        boolean playAgain = true;
        System.out.println(" JAVA QUIZ GAME");

        while (playAgain)
        {
            int score = 0;

            score += question1();
            score += question2();

            score += question3();
            score += question4();

            score += question5();

            score += question6();
            score += question7();
            score += question8();
            score += question9();
            score += question10();

            showResult(score);

            System.out.print("\nDo you want to play again? (yes/no): ");
            String answer = input.next();

            if (!answer.equalsIgnoreCase("yes"))
            {
                playAgain = false;
            }
        }

        System.out.println("\nThanks for playing!");
    }


    public static int question1()
    {
        System.out.println("\n1. Which language is used to create this quiz?");
        System.out.println("A. Python");
        System.out.println("B. Java");
        System.out.println("C. HTML");
        System.out.println("D. C++");

        System.out.print("Your answer: ");
        String answer = input.next();

        if (answer.equalsIgnoreCase("B"))
        {
            System.out.println("Correct!");
            return 1;
        }

        System.out.println("Wrong! The answer was Java.");
        return 0;
    }
    
    public static int question2()
    {
        System.out.println("\n2. Which planet is known as the Red Planet?");
        System.out.println("A. Earth");
        System.out.println("B. Venus");
        System.out.println("C. Mars");
        System.out.println("D. Jupiter");

        System.out.print("Your answer: ");
        String answer = input.next();

        if (answer.equalsIgnoreCase("C"))
        {
            System.out.println("Correct!");
            return 1;
        }

        System.out.println("Wrong! The answer was Mars.");
        return 0;
    }

    public static int question3()
    {
        System.out.println("\n3. How many days are there in a week?");
        System.out.println("A. 5");
        System.out.println("B. 6");
        System.out.println("C. 7");
        System.out.println("D. 8");

        System.out.print("Your answer: ");
        String answer = input.next();

        if (answer.equalsIgnoreCase("C"))
        {
            System.out.println("Correct!");
            return 1;
        }

        System.out.println("Wrong! The answer was 7.");
        return 0;
    }

    public static int question4()
    {
        System.out.println("\n4. What is the largest ocean on Earth?");
        System.out.println("A. Atlantic Ocean");
        System.out.println("B. Indian Ocean");
        System.out.println("C. Arctic Ocean");
        System.out.println("D. Pacific Ocean");

        System.out.print("Your answer: ");
        String answer = input.next();

        if (answer.equalsIgnoreCase("D"))
        {
            System.out.println("Correct!");
            return 1;
        }

        System.out.println("Wrong! The answer was Pacific Ocean.");

        return 0;
    }

    public static int question5()
    {
        System.out.println("\n5. What do i like the most?");
        System.out.println("A. Art and craft");
        System.out.println("B. Anime and Online Games");
        System.out.println("C. You");
        System.out.println("D. Music");

        System.out.print("Your answer: ");
        String answer = input.next();

        if (answer.equalsIgnoreCase("B"))
        {
            System.out.println("Correct!");
            return 1;
        }

        System.out.println("Wrong! The answer was Anime & Online Games.");
        return 0;
    }

    public static int question6()
    {
        System.out.println("\n6. Which device is used to type text into a computer?");
        System.out.println("A. Monitor");
        System.out.println("B. Keyboard");
        System.out.println("C. charger");
        System.out.println("D. watch");

        System.out.print("Your answer: ");
        String answer = input.next();

        if (answer.equalsIgnoreCase("B"))
        {
            System.out.println("Correct!");
            return 1;
        }

        System.out.println("Wrong! The answer was Keyboard.");
        return 0;
    }

    public static int question7()
    {
        System.out.println("\n7. How many continents are there?");
        System.out.println("A. 5");
        System.out.println("B. 6");
        System.out.println("C. 7");
        System.out.println("D. 8");

        System.out.print("Your answer: ");
        String answer = input.next();

        if (answer.equalsIgnoreCase("C"))
        {
            System.out.println("Correct!");
            return 1;
        }

        System.out.println("Wrong! The answer was 7.");
        return 0;
    }

    public static int question8()
    {
        System.out.println("\n8. Which gas do humans breathe?");
        System.out.println("A. Oygen");
        System.out.println("B. Carbon dioxide");
        System.out.println("C. red0x");
        System.out.println("D. hydrogen");

        System.out.print("Your answer: ");
        String answer = input.next();

        if (answer.equalsIgnoreCase("A"))
        {
            System.out.println("Correct!");
            return 1;
        }

        System.out.println("Wrong! The answer was Oxygen.");
        return 0;
    }

    public static int question9()
    {
        System.out.println("\n9. Which keyword is used to create a class in Java?");
        System.out.println("A. function");
        System.out.println("B. define");
        System.out.println("C. class");
        System.out.println("D. object");

        System.out.print("Your answer: ");
        String answer = input.next();

        if (answer.equalsIgnoreCase("C"))
        {
            System.out.println("Correct!");
            return 1;
        }

        System.out.println("Wrong! The answer was class.");
        return 0;
    }

    public static int question10()
    {
        System.out.println("\n10. Which symbol ends most Java statements?");
        System.out.println("A. .");
        System.out.println("B. :");
        System.out.println("C. ;");
        System.out.println("D. ,");

        System.out.print("Your answer: ");
        String answer = input.next();

        if (answer.equalsIgnoreCase("C"))
        {
            System.out.println("Correct!");
            return 1;
        }

        System.out.println("Wrong! The answer was ;");
        return 0;
    }

    public static void showResult(int score)
    {
        double percentage = score * 10;
        System.out.println(" QUIZ RESULT");
        System.out.println("Score: " + score + "/10");
        System.out.println("Percentage: " + percentage + "%");

        if (score >= 9)
        {
            System.out.println("Excellent!");
        }
        else if (score >= 7)
        {
            System.out.println("Great job!");
        }
        else if (score >= 5)
        {
            System.out.println("Good effort!");
        }
        else
        {
            System.out.println("Keep practicing!");
        }
    }
}