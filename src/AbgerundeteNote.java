public class AbgerundeteNote {

    public static int[] getRoundedGrades(int[] grades) {
        int[] rounded = new int[grades.length];

        for (int i = 0; i < grades.length; i++) {
            int grade = grades[i];

            if (grade < 38) {
                rounded[i] = grade;
            } else {
                int nextMultipleOf5 = ((grade / 5) + 1) * 5;
                if (nextMultipleOf5 - grade < 3) {
                    rounded[i] = nextMultipleOf5;
                } else {
                    rounded[i] = grade;
                }
            }
        }
        return rounded;
    }
}
