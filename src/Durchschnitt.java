public class Durchschnitt {

    public static double getAverage(int[] grades) {
        int sum = 0;
        for (int grade : grades) {
            sum += grade;
        }
        double average = (double) sum / grades.length;

        return Math.round(average * 100.0) / 100.0;

    }
}