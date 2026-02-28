package jecrc.week_1_assessment.task1;


import java.util.List;

public class TrainingReport {
    List<Trainee> trainees;

    public TrainingReport(List<Trainee> trainees) {
        this.trainees = trainees;
    }

    public void generateReport() {
        double highestScore = 0;
        String topName = "";

        System.out.println("Trainee Details:");

        for (Trainee t : trainees) {
            t.displayDetails();
            double score = t.calculateProgressScore();
            System.out.println("Progress Score: " + score);
            System.out.println();

            if (score > highestScore) {
                highestScore = score;
                topName = t.name;
            }
        }

        System.out.println("Top Performer:");
        System.out.println(topName + " with a score of " + highestScore);
    }
}