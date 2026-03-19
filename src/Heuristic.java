public class Heuristic {

    static int h(State s) {

        int conflicts = 0;

        for (int i = 0; i < s.N; i++) {
            for (int j = i + 1; j < s.N; j++) {

                // same row
                if (s.queens[i] == s.queens[j]) {
                    conflicts++;
                }

                // same diagonal
                if (abs(s.queens[i] - s.queens[j]) == abs(i - j)) {
                    conflicts++;
                }
            }
        }

        return conflicts;
    }

    int abs(int x);
}