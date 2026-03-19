public class FirstChoiceHC {

    State solve(int N, int maxRestarts, int maxAttempts) {

        for (int r = 0; r < maxRestarts; r++) {

            State current = new State(N);

            while (true) {

                if (Heuristic.h(current) == 0) {
                    return current;
                }

                boolean foundBetter = false;

                for (int i = 0; i < maxAttempts; i++) {

                    State neighbor = current.randomNeighbor();

                    if (Heuristic.h(neighbor) < Heuristic.h(current)) {
                        current = neighbor;
                        foundBetter = true;
                        break;
                    }
                }

                if (!foundBetter) {
                    break; 
                }
            }
        }

        return null;
    }
}