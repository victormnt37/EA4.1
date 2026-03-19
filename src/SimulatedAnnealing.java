public class SimulatedAnnealing {

    State solve(int N) {

        State current = new State(N);
        int t = 1;

        while (true) {

            double T = schedule(t);

            if (T == 0) {
                return current;
            }

            if (Heuristic.h(current) == 0) {
                return current;
            }

            State neighbor = current.randomNeighbor();
            int delta = Heuristic.h(neighbor) - Heuristic.h(current);

            if (delta < 0) {
                current = neighbor;
            } else {

                double probability = exp(-delta / T);

                if (randomDouble(0, 1) < probability) {
                    current = neighbor;
                }
            }

            t++;
        }
    }

    // Función de enfriamiento (ejemplo)
    double schedule(int t) {
        return 1.0 / t;
    }

    double exp(double x);
    double randomDouble(double min, double max);
}