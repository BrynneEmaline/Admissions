import java.util.*;

public class Admission {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        introMessage();

        double applicant1OverallScore = processApplicant(scanner, 1);
        double applicant2OverallScore = processApplicant(scanner, 2);

        System.out.println("First applicant overall score = " + round1(applicant1OverallScore));
        System.out.println("Second applicant overall score = " + round1(applicant2OverallScore));

        System.out.println(comparison(applicant1OverallScore, applicant2OverallScore));
    }

    // Prints the introduction message
    public static void introMessage() {
        System.out.println("""
               This program compares two applicants to
               determine which one seems like the stronger
               applicant. For each candidate I will need
               either SAT or ACT scores plus a weighted GPA.
               """);
    }

    // Prompts for applicant exam type (SAT or ACT)
    // Calls corresponding exam score method and returns overall score
    public static double processApplicant(Scanner scanner, int applicantNumber) {
        System.out.println("Information for applicant #" + applicantNumber + ":");
        System.out.print("    do you have 1) SAT scores or 2) ACT scores? ");

        int input = scanner.nextInt();
        double examScore;

        if (input == 1) {
            examScore = satScore(scanner);
        } else {
            examScore = actScore(scanner);
        }

        double gpaScore = gpaScore(scanner);

        return overallScore(gpaScore, examScore);
    }

    // Prompts for SAT specific applicant scores, calculates SAT exam score,
    // prints it, and returns the calculated score
    public static double satScore(Scanner scanner) {
        System.out.print("    SAT math? ");
        double math = scanner.nextDouble();

        System.out.print("    SAT critical reading? ");
        double reading = scanner.nextDouble();

        System.out.print("    SAT writing? ");
        double writing = scanner.nextDouble();

        double examScore = (2 * math + reading + writing) / 32;
        System.out.println("    exam score = " + round1(examScore));

        return examScore;
    }

    // Prompts for ACT specific applicant scores, calculates ACT exam score,
    // prints it, and returns the calculated score
    public static double actScore(Scanner scanner) {
        System.out.print("    ACT English? ");
        double english = scanner.nextDouble();

        System.out.print("    ACT math? ");
        double math = scanner.nextDouble();

        System.out.print("    ACT reading? ");
        double reading = scanner.nextDouble();

        System.out.print("    ACT science? ");
        double science = scanner.nextDouble();

        double examScore = (english + 2 * math + reading + science) / 1.8;
        System.out.println("    exam score = " + round1(examScore));

        return examScore;
    }

    // Prompts for GPA, max GPA, and transcript multiplier
    // Calculates GPA score, prints it, and returns the calculated score
    public static double gpaScore(Scanner scanner) {
        System.out.print("    overall GPA? ");
        double gpa = scanner.nextDouble();

        System.out.print("    max GPA? ");
        double max = scanner.nextDouble();

        System.out.print("    Transcript Multiplier? ");
        double multiplier = scanner.nextDouble();

        double gpaScore = ((gpa) / (max)) * 100 * multiplier;
        System.out.println("    GPA score = " + round1(gpaScore));
        System.out.println();

        return gpaScore;
    }

    // Calculates overall applicant score by summing GPA and exam scores
    public static double overallScore(double gpa, double exam) {
        return gpa + exam;
    }

    // Rounds a given value to one decimal place
    public static double round1(double val) {
        return Math.round(val * 10) / 10.0;
    }

    // Compares two applicants' overall scores and returns a message indicating which is stronger
    public static String comparison(double score1, double score2) {
        if (score1 > score2) {
            return "The first applicant seems to be better";
        } else if (score2 > score1) {
            return "The second applicant seems to be better";
        } else {
            return "The two applicants seem to be equal";
        }
    }
}
