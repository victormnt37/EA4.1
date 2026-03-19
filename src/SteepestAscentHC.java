public class SteepestAscentHC {

    State solve(int N, int maxRestarts) {

        for (int r = 0; r < maxRestarts; r++) {

            State current = new State(N);

            while (true) {

                if (Heuristic.h(current) == 0) {
                    return current;
                }

                State bestNeighbor = null;
                int bestH = Integer.MAX_VALUE;

                for (State neighbor : current.getNeighbors()) {

                    int value = Heuristic.h(neighbor);

                    if (value < bestH) {
                        bestH = value;
                        bestNeighbor = neighbor;
                    }
                }

                if (bestH >= Heuristic.h(current)) {
                    break;
                }

                current = bestNeighbor;
            }
        }

        return null; // failure
    }
}