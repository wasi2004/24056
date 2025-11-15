package randomgen;

public class NovelRandomGenerator {
    public static int generate(int seed, int bound) {
        if (bound == 0) return 0;

        double f = (seed * ((double)bound / seed - 1));

        if (f <= bound) {
            int r = (int)(Math.abs(f) % bound);
            return r;
        } else {
            int r = Math.abs(seed << 1) % bound;
            return r;
        }
    }

    public static double generate(double seed, double bound) {
        if (bound == 0) return 0;

        double f = seed * (bound / seed - 1);

        if (f <= bound) {
            return Math.abs(f % bound);
        } else {
            return Math.abs((seed * 2) % bound);
        }
    }

    public static float generate(float seed, float bound) {
        if (bound == 0) return 0;

        float f = seed * (bound / seed - 1);

        if (f <= bound) {
            return Math.abs(f % bound);
        } else {
            return Math.abs((seed * 2) % bound);
        }
    }

    public static double generate(int seed, double bound) {
        if (bound == 0) return 0;

        double f = seed * (bound / seed - 1);

        if (f <= bound) {
            return Math.abs(f % bound);
        } else {
            return Math.abs((seed * 2.0) % bound);
        }
    }

       public static int generate() {
        int seed = (int)(System.currentTimeMillis() % 9999);
        return generate(seed, 1000);
    }
}
