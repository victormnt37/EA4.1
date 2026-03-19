public class State {

    int N;
    int[] queens; // queens[i]

    State(int N) {
        this.N = N;
        queens = new int[N];

        for (int i = 0; i < N; i++) {
            queens[i] = randomInt(0, N - 1);
        }
    }

    State(int[] q) {
        this.N = q.length;
        this.queens = copyArray(q);
    }

    List<State> getNeighbors() {
        List<State> neighbors = new List<>();

        for (int col = 0; col < N; col++) {
            for (int row = 0; row < N; row++) {

                if (row != queens[col]) {
                    int[] newQ = copyArray(queens);
                    newQ[col] = row;
                    neighbors.add(new State(newQ));
                }
            }
        }

        return neighbors;
    }

    State randomNeighbor() {
        int col = randomInt(0, N - 1);
        int row = randomInt(0, N - 1);

        while (row == queens[col]) {
            row = randomInt(0, N - 1);
        }

        int[] newQ = copyArray(queens);
        newQ[col] = row;

        return new State(newQ);
    }

    // ---- Auxiliary functions ----

    int randomInt(int min, int max);
    int[] copyArray(int[] arr);
}