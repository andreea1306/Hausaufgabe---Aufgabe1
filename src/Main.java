import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        int[] grades = {29, 37, 38, 41, 84, 67};

        int[] insufficient = NichtAusreichendeNote.getInsufficientNotes(grades);
        System.out.println("1. Nicht ausreichende Noten: " + Arrays.toString(insufficient));

        double average = Durchschnitt.getAverage(grades);
        System.out.println("2. Durchschnittswert: " + average);


    }
}
