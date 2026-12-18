
package ScholarshipPaymentSystem;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;
import weka.classifiers.trees.RandomForest;
import weka.core.Attribute;
import weka.core.DenseInstance;
import weka.core.Instances;

import java.util.ArrayList;

@Service
public class MLFraudPredictionService {

    private RandomForest model;
    private Instances trainingData;

    @PostConstruct
    public void trainModel() throws Exception {

        ArrayList<Attribute> attributes = new ArrayList<>();

        attributes.add(new Attribute("amount"));
        attributes.add(new Attribute("consent"));
        attributes.add(new Attribute("sameAccount"));
        attributes.add(new Attribute("previousAttempts"));

        ArrayList<String> classes = new ArrayList<>();
        classes.add("SAFE");
        classes.add("FRAUD");

        attributes.add(new Attribute("result", classes));

        trainingData = new Instances(
                "ScholarshipFraudData", attributes, 0);

        trainingData.setClassIndex(4);

        addTrainingRecord(10000, 1, 1, 0, "SAFE");
        addTrainingRecord(25000, 1, 1, 1, "SAFE");
        addTrainingRecord(30000, 1, 1, 0, "SAFE");
        addTrainingRecord(45000, 1, 1, 1, "SAFE");
        addTrainingRecord(15000, 0, 1, 0, "FRAUD");
        addTrainingRecord(25000, 0, 1, 3, "FRAUD");
        addTrainingRecord(70000, 1, 0, 0, "FRAUD");
        addTrainingRecord(80000, 0, 0, 2, "FRAUD");
        addTrainingRecord(60000, 1, 1, 4, "FRAUD");
        addTrainingRecord(20000, 1, 0, 3, "FRAUD");

        model = new RandomForest();
        model.setNumIterations(100);
        model.buildClassifier(trainingData);
    }

    private void addTrainingRecord(
            double amount,
            double consent,
            double sameAccount,
            double previousAttempts,
            String result) {

        double[] values = new double[5];

        values[0] = amount;
        values[1] = consent;
        values[2] = sameAccount;
        values[3] = previousAttempts;
        values[4] = classesIndex(result);

        trainingData.add(new DenseInstance(1.0, values));
    }

    private double classesIndex(String result) {
        return trainingData.classAttribute().indexOfValue(result);
    }

    public String predictFraud(
            double amount,
            boolean studentConsent,
            boolean sameAccount,
            int previousAttempts) throws Exception {

        DenseInstance transaction = new DenseInstance(5);

        transaction.setValue(trainingData.attribute("amount"), amount);
        transaction.setValue(trainingData.attribute("consent"),
                studentConsent ? 1 : 0);
        transaction.setValue(trainingData.attribute("sameAccount"),
                sameAccount ? 1 : 0);
        transaction.setValue(trainingData.attribute("previousAttempts"),
                previousAttempts);

        transaction.setDataset(trainingData);

        double prediction = model.classifyInstance(transaction);

        return trainingData.classAttribute()
                .value((int) prediction);
    }
}

