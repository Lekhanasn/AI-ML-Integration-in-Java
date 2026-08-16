public class StandardScaler {
    private double[] means;
    private double[] stdDevs;

    public void fit(double[][] x) {
        int rows = x.length;
        int cols = x[0].length;
        means = new double[cols];
        stdDevs = new double[cols];

        for (int j = 0; j < cols; j++) {
            double sum = 0;
            for (double[] row : x) sum += row[j];
            means[j] = sum / rows;

            double variance = 0;
            for (double[] row : x) {
                double d = row[j] - means[j];
                variance += d * d;
            }
            stdDevs[j] = Math.sqrt(variance / rows);
            if (stdDevs[j] == 0) stdDevs[j] = 1;
        }
    }

    public double[][] transform(double[][] x) {
        double[][] result = new double[x.length][x[0].length];
        for (int i = 0; i < x.length; i++) {
            for (int j = 0; j < x[i].length; j++) {
                result[i][j] = (x[i][j] - means[j]) / stdDevs[j];
            }
        }
        return result;
    }

    public double[] transform(double[] x) {
        double[] result = new double[x.length];
        for (int j = 0; j < x.length; j++) {
            result[j] = (x[j] - means[j]) / stdDevs[j];
        }
        return result;
    }
}
