import java.util.Arrays;
import java.util.Comparator;

public class KNNClassifier {
    private final int k;
    private double[][] trainX;
    private int[] trainY;

    public KNNClassifier(int k) {
        if (k <= 0) throw new IllegalArgumentException("k must be positive");
        this.k = k;
    }

    public void fit(double[][] x, int[] y) {
        if (x.length != y.length || x.length == 0) {
            throw new IllegalArgumentException("Training data is invalid");
        }
        trainX = x;
        trainY = y;
    }

    public int predict(double[] sample) {
        Neighbor[] neighbors = new Neighbor[trainX.length];
        for (int i = 0; i < trainX.length; i++) {
            neighbors[i] = new Neighbor(euclidean(sample, trainX[i]), trainY[i]);
        }
        Arrays.sort(neighbors, Comparator.comparingDouble(n -> n.distance));

        int yes = 0;
        int no = 0;
        int limit = Math.min(k, neighbors.length);
        for (int i = 0; i < limit; i++) {
            if (neighbors[i].label == 1) yes++; else no++;
        }
        return yes > no ? 1 : 0;
    }

    private double euclidean(double[] a, double[] b) {
        double sum = 0;
        for (int i = 0; i < a.length; i++) {
            double d = a[i] - b[i];
            sum += d * d;
        }
        return Math.sqrt(sum);
    }

    private record Neighbor(double distance, int label) {}
}
