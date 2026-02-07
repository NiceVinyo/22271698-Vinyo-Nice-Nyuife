public class GradeReporter {

    public static void executeGradeReport(double score) {
        if (!validateScore(score)) {
            System.out.println("Invalid Score");
            return;
        }

        char grade = calculateLetterGrade(score);

        displayPerformanceMessage(grade);
    }

    private static boolean validateScore(double score) {
        return score >= 0.0 && score <= 100.0;
    }

    private static char calculateLetterGrade(double score) {
        if (score >= 90.0)
            return 'A';
        if (score >= 80.0)
            return 'B';
        if (score >= 70.0)
            return 'C';
        if (score >= 60.0)
            return 'D';
        return 'F';
    }

    private static void displayPerformanceMessage(char grade) {
        switch (grade) {
            case 'A':
                System.out.println("Excellent");
                break;
            case 'B':
                System.out.println(" Very Good !");
                break;
            case 'C':
                System.out.println("Good.");
                break;
            case 'D':
                System.out.println("You passed");
                break;
            case 'F':
                System.out.println("credit.");
                break;
            default:
                System.out.println("Unknown grade.");
        }
    }

    public static void main(String[] args) {
        executeGradeReport(93.5);
        executeGradeReport(-1);
        executeGradeReport(77.0);
    }
}
