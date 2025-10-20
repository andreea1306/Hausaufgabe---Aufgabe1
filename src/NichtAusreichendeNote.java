public class NichtAusreichendeNote {

    public static int[] getInsufficientNotes(int[] grades) {
        int count = 0;
        for (int grade : grades) {
            if (grade < 40) {
                count++;
            }
        }

        int[] result = new int[count];
        int index = 0;

        for (int grade : grades) {
            if (grade < 40) {
                result[index] = grade;
                index++;
            }
        }

        return result;
    }
}
