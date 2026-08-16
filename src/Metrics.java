public class Metrics {
    public static double accuracy(int[] actual, int[] predicted) {
        int correct = 0;
        for (int i = 0; i < actual.length; i++) if (actual[i] == predicted[i]) correct++;
        return 100.0 * correct / actual.length;
    }

    public static void printConfusionMatrix(int[] actual, int[] predicted) {
        int tp = 0, tn = 0, fp = 0, fn = 0;
        for (int i = 0; i < actual.length; i++) {
            if (actual[i] == 1 && predicted[i] == 1) tp++;
            else if (actual[i] == 0 && predicted[i] == 0) tn++;
            else if (actual[i] == 0) fp++;
            else fn++;
        }
        System.out.println("\nConfusion Matrix");
        System.out.println("                Predicted");
        System.out.println("             Stay   Leave");
        System.out.printf("Actual Stay   %4d   %5d%n", tn, fp);
        System.out.printf("Actual Leave  %4d   %5d%n", fn, tp);
    }
}
