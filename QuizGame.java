import java.util.Scanner;

public class QuizGame
{
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args)
    {
        boolean playAgain = true;
        System.out.println("        JAVA QUIZ GAME");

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
        System.out.println("1. Python");
        System.out.println("2. Java");
        System.out.println("3. HTML");
        System.out.println("4. C++");

        System.out.print("Your answer: ");
        int answer = input.nextInt();

        if (answer == 2)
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
        System.out.println("1. Earth");
        System.out.println("2. Venus");
        System.out.println("3. Mars");
        System.out.println("4. Jupiter");

        System.out.print("Your answer: ");
        int answer = input.nextInt();

        if (answer == 3)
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
        System.out.println("1. 5");
        System.out.println("2. 6");
        System.out.println("3. 7");
        System.out.println("4. 8");

        System.out.print("Your answer: ");
        int answer = input.nextInt();

        if (answer == 3)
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
        System.out.println("1. Atlantic Ocean");
        System.out.println("2. Indian Ocean");
        System.out.println("3. Arctic Ocean");
        System.out.println("4. Pacific Ocean");

        System.out.print("Your answer: ");
        int answer = input.nextInt();

        if (answer == 4)
        {
            System.out.println("Correct!");
            return 1;
        }

        System.out.println("Wrong! The answer was Pacific Ocean.");
        return 0;
    }

    public static int question5()
    {
        System.out.println("\n5. what do i like?");
        System.out.println("1. Eating & Fighting");
        System.out.println("2. Anime & Online Games");
        System.out.println("3. You");
        System.out.println("4. Pencil");

        System.out.print("Your answer: ");
        int answer = input.nextInt();

        if (answer == 2)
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
        System.out.println("1. Monitor");
        System.out.println("2. Keyboard");
        System.out.println("3. charger");
        System.out.println("4. watch");

        System.out.print("Your answer: ");
        int answer = input.nextInt();

        if (answer == 2)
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
        System.out.println("1. 5");
        System.out.println("2. 6");
        System.out.println("3. 7");
        System.out.println("4. 8");

        System.out.print("Your answer: ");
        int answer = input.nextInt();

        if (answer == 3)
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
        System.out.println("1. Oygen");
        System.out.println("2. Carbon dioxide");
        System.out.println("3. red0x");
        System.out.println("4. hydrogen");

        System.out.print("Your answer: ");
        int answer = input.nextInt();

        if (answer == 1)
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
        System.out.println("1. function");
        System.out.println("2. define");
        System.out.println("3. class");
        System.out.println("4. object");

        System.out.print("Your answer: ");
        int answer = input.nextInt();

        if (answer == 3)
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
        System.out.println("1. .");
        System.out.println("2. :");
        System.out.println("3. ;");
        System.out.println("4. ,");

        System.out.print("Your answer: ");
        int answer = input.nextInt();

        if (answer == 3)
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
        System.out.println("          QUIZ RESULT");
        System.out.println("Score: " + score + "/10");
        System.out.println("Percentage: " + percentage + "%");

        if (score >= 9)
        {
            System.out.println("Excellent! 🔥");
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