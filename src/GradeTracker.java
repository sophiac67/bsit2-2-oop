import java.util.*;

public class GradeTracker {

    static int[] cutoffs = {90, 80, 70, 60};
    static char[] letters = {'A', 'B', 'C', 'D', 'F'};

    static char letterFor(double grade) {
        for (int i = 0; i < cutoffs.length; i++) {
            if (grade >= cutoffs[i]) {
                return letters[i];
            }
        }
        return letters[letters.length - 1];
    }
}