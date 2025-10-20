public class MaximaleNote {

    public static int getMaxRoundedGrade(int[] grades) {
        int[] rounded = AbgerundeteNote.getRoundedGrades(grades);
        int max = rounded[0];

        for (int grade : rounded) {
            if (grade > max) {
                max = grade;
            }
        }
        return max;
    }
}
