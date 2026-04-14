import java.util.Scanner;

class Feedback {
    int score;
    String comment;

    Feedback(int s, String c) {
        score = s;
        comment = c;
    }
}

class Analyzer {

    Feedback f;

    void setFeedback(Feedback fb) {
        f = fb;
    }

    void analyze() {

        int score = f.score;

        switch (score) {
            case 5:
                System.out.println("Customer Sentiment: Excellent");
                break;

            case 4:
                System.out.println("Customer Sentiment: Good");
                break;

            case 3:
                System.out.println("Customer Sentiment: Average");
                break;

            case 2:
            case 1:
                System.out.println("Customer Sentiment: Poor");
                break;

            default:
                System.out.println("Invalid Rating");
        }
    }
}

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter rating (1-5): ");
        int score = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter comment: ");
        String comment = sc.nextLine();

        Feedback f = new Feedback(score, comment);

        Analyzer a = new Analyzer();
        a.setFeedback(f);
        a.analyze();
    }
}