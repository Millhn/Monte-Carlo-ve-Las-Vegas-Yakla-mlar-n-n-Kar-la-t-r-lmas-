import java.util.Random;

public class RandomizedAnalysis {


    static final int STUDENT_ID = 123456;
    static final int N = 100000;
    static final int EXPERIMENTS = 100;
    static final int TARGET = 3;

    // MAIN
    public static void main(String[] args) {

        Random rand = new Random(STUDENT_ID);

        int[] data = generateData(N, rand);


        double p = calculateTrueProbability(data, TARGET);

        System.out.println("True probability p = " + p);
        System.out.println("Theoretical Las Vegas E[X] = " + (1.0 / p));
        System.out.println("Theoretical MC error (k=1000) = " + Math.pow(1 - p, 1000));

        runMonteCarlo(data, rand, p);
        runLasVegas(data, rand, p);
    }


    // DATA GENERATION
    static int[] generateData(int n, Random rand) {
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = rand.nextInt(1_000_000);
        }
        return arr;
    }

    static boolean isSpecial(int x, int target) {
        return x % 7 == target;
    }


    // TRUE PROBABILITY
    static double calculateTrueProbability(int[] arr, int target) {
        int count = 0;
        for (int x : arr) {
            if (isSpecial(x, target)) count++;
        }
        return (double) count / arr.length;
    }


    // MONTE CARLO
    static double monteCarlo(int[] arr, int k, int target, Random rand) {
        int n = arr.length;
        int hit = 0;

        for (int i = 0; i < k; i++) {
            int idx = rand.nextInt(n);
            if (isSpecial(arr[idx], target)) {
                hit++;
            }
        }

        return (double) hit / k * n;
    }

    static void runMonteCarlo(int[] arr, Random rand, double p) {

        double totalTime = 0;
        double totalError = 0;

        int k = 50;

        for (int i = 0; i < EXPERIMENTS; i++) {

            long start = System.nanoTime();

            double estimate = monteCarlo(arr, k, TARGET, rand);

            long end = System.nanoTime();

            double timeMs = (end - start) / 1_000_000.0;
            totalTime += timeMs;

            double realValue = p * arr.length;
            double error = Math.abs(realValue - estimate) / arr.length;
            totalError += error;
        }

        System.out.println("\n=== MONTE CARLO ===");
        System.out.println("Avg Time (ms): " + (totalTime / EXPERIMENTS));
        System.out.println("Avg Error: " + (totalError / EXPERIMENTS));
        System.out.println("Theoretical Error: " + Math.pow(1 - p, k));
    }


    // LAS VEGAS
    static int lasVegas(int[] arr, int target, Random rand) {
        int steps = 0;
        int n = arr.length;

        while (true) {
            int idx = rand.nextInt(n);
            steps++;

            if (isSpecial(arr[idx], target)) {
                break;
            }
        }

        return steps;
    }

    static void runLasVegas(int[] arr, Random rand, double p) {

        double totalTime = 0;
        double totalSteps = 0;
        double totalStepsSq = 0;

        for (int i = 0; i < EXPERIMENTS; i++) {

            long start = System.nanoTime();

            int steps = lasVegas(arr, TARGET, rand);

            long end = System.nanoTime();

            double timeMs = (end - start) / 1_000_000.0;

            totalTime += timeMs;
            totalSteps += steps;
            totalStepsSq += steps * steps;
        }

        double mean = totalSteps / EXPERIMENTS;
        double variance = (totalStepsSq / EXPERIMENTS) - (mean * mean);
        double std = Math.sqrt(variance);

        System.out.println("\n=== LAS VEGAS ===");
        System.out.println("Avg Time (ms): " + (totalTime / EXPERIMENTS));
        System.out.println("Avg Steps: " + mean);
        System.out.println("Std Dev Steps: " + std);
        System.out.println("Theoretical E[X]: " + (1.0 / p));
    }
}