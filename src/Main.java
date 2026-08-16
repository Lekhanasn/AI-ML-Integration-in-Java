import javax.swing.*;
import java.awt.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {
    private static final String DATASET = "dataset/employee_data.csv";
    private static KNNClassifier model;
    private static StandardScaler scaler;
    private static boolean trained;

    public static void main(String[] args) {
        System.out.println("==============================================");
        System.out.println(" AI/ML Integration in Java");
        System.out.println(" Employee Attrition Prediction System");
        System.out.println("==============================================");

        try {
            trainModel();
            if (GraphicsEnvironment.isHeadless()) {
                runConsoleDemo();
            } else {
                try {
                    launchGui();
                } catch (Throwable guiError) {
                    System.out.println("\nGUI could not be started. Running console demo instead.");
                    runConsoleDemo();
                }
            }
        } catch (Exception e) {
            System.err.println("Project failed to start: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private static void trainModel() throws Exception {
        if (!Files.exists(Path.of(DATASET))) {
            throw new IllegalStateException("Dataset not found: " + DATASET);
        }

        List<Record> records = DataSetLoader.load(DATASET);
        Collections.shuffle(records, new java.util.Random(42));

        int split = (int) Math.round(records.size() * 0.8);
        List<Record> train = records.subList(0, split);
        List<Record> test = records.subList(split, records.size());

        double[][] trainX = new double[train.size()][];
        int[] trainY = new int[train.size()];
        for (int i = 0; i < train.size(); i++) {
            trainX[i] = train.get(i).features();
            trainY[i] = train.get(i).label();
        }

        double[][] testX = new double[test.size()][];
        int[] testY = new int[test.size()];
        for (int i = 0; i < test.size(); i++) {
            testX[i] = test.get(i).features();
            testY[i] = test.get(i).label();
        }

        scaler = new StandardScaler();
        scaler.fit(trainX);
        trainX = scaler.transform(trainX);
        testX = scaler.transform(testX);

        model = new KNNClassifier(5);
        model.fit(trainX, trainY);

        int[] predictions = new int[testX.length];
        for (int i = 0; i < testX.length; i++) predictions[i] = model.predict(testX[i]);

        double accuracy = Metrics.accuracy(testY, predictions);
        Metrics.printConfusionMatrix(testY, predictions);
        System.out.printf("\nTraining records : %d%n", train.size());
        System.out.printf("Testing records  : %d%n", test.size());
        System.out.printf("Model accuracy   : %.2f%%%n", accuracy);
        trained = true;
    }

    private static void runConsoleDemo() {
        System.out.println("\nGUI is not available in this environment, so a console demo is shown.");
        Employee sample = new Employee(28, 3500, 1, 2, 1, 2);
        int prediction = model.predict(scaler.transform(sample.toArray()));
        System.out.println("Sample employee: Age=28, Income=3500, JobLevel=1, Years=2, Overtime=Yes, Satisfaction=2");
        System.out.println("Sample prediction: " + (prediction == 1 ? "Employee may leave." : "Employee is likely to stay."));
    }

    private static void launchGui() {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("AI/ML Integration in Java - Employee Attrition Predictor");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(620, 560);
            frame.setLocationRelativeTo(null);

            JPanel root = new JPanel(new BorderLayout(12, 12));
            root.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

            JLabel title = new JLabel("Employee Attrition Prediction", SwingConstants.CENTER);
            title.setFont(new Font("SansSerif", Font.BOLD, 24));
            root.add(title, BorderLayout.NORTH);

            JPanel form = new JPanel(new GridLayout(6, 2, 10, 10));
            JTextField age = new JTextField("30");
            JTextField income = new JTextField("4500");
            JTextField jobLevel = new JTextField("2");
            JTextField years = new JTextField("5");
            JComboBox<String> overtime = new JComboBox<>(new String[]{"No", "Yes"});
            JComboBox<String> satisfaction = new JComboBox<>(new String[]{"1", "2", "3", "4"});

            form.add(new JLabel("Age:")); form.add(age);
            form.add(new JLabel("Monthly Income:")); form.add(income);
            form.add(new JLabel("Job Level (1-5):")); form.add(jobLevel);
            form.add(new JLabel("Years at Company:")); form.add(years);
            form.add(new JLabel("Overtime:")); form.add(overtime);
            form.add(new JLabel("Job Satisfaction (1-4):")); form.add(satisfaction);
            root.add(form, BorderLayout.CENTER);

            JPanel bottom = new JPanel(new BorderLayout(8, 8));
            JButton predict = new JButton("Predict Attrition");
            JLabel result = new JLabel("Enter employee details and click Predict.", SwingConstants.CENTER);
            result.setFont(new Font("SansSerif", Font.BOLD, 16));

            predict.addActionListener(event -> {
                try {
                    if (!trained) throw new IllegalStateException("Model is not trained.");
                    Employee employee = new Employee(
                            parse(age.getText(), "Age"),
                            parse(income.getText(), "Monthly Income"),
                            parse(jobLevel.getText(), "Job Level"),
                            parse(years.getText(), "Years at Company"),
                            overtime.getSelectedItem().equals("Yes") ? 1 : 0,
                            Double.parseDouble((String) satisfaction.getSelectedItem())
                    );

                    double[] scaled = scaler.transform(employee.toArray());
                    int prediction = model.predict(scaled);
                    if (prediction == 1) {
                        result.setText("Prediction: Employee may leave the company.");
                    } else {
                        result.setText("Prediction: Employee is likely to stay.");
                    }
                } catch (NumberFormatException ex) {
                    result.setText("Please enter valid numeric values.");
                } catch (Exception ex) {
                    result.setText("Error: " + ex.getMessage());
                }
            });

            bottom.add(predict, BorderLayout.NORTH);
            bottom.add(result, BorderLayout.CENTER);
            root.add(bottom, BorderLayout.SOUTH);

            frame.setContentPane(root);
            frame.setVisible(true);
        });
    }

    private static double parse(String value, String field) {
        double number = Double.parseDouble(value.trim());
        if (Double.isNaN(number) || Double.isInfinite(number)) {
            throw new NumberFormatException(field + " is invalid");
        }
        return number;
    }
}
