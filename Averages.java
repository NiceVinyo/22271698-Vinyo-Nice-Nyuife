public class Averages {

    public static double calculateClassAverage(double score1, double score2) {
        return (score1 + score2) / 2.0;
    }

    public static double calculateClassAverage(double score1, double score2, double score3) {
        return (score1 + score2 + score3) / 3.0;
    }

    public static double calculateClassAverage(double[] scores) {
        if (scores == null || scores.length == 0) {
            return 0.0; 
        }

        double sum = 0.0;
        for (double s : scores) {
            sum += s;
        }
        return sum / scores.length;
    }

    public static void main(String[] args) {
        System.out.println(calculateClassAverage(20.0, 40.0)); 
        System.out.println(calculateClassAverage(50.0, 90.0, 45.0));           
        System.out.println(calculateClassAverage(new double[]{65, 50, 10}));   
    }
}