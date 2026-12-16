package org.carlos;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@EqualsAndHashCode
@Getter
@Setter
public class Assignment {
    private String assignmentId;
    private String assignmentName;
    private double weight;
    private List<Integer> scores;

    private static int nextId = 1;

    public Assignment(String assignmentName, double weight) {
        this.assignmentId = String.format("A%02d", nextId);
        this.assignmentName = assignmentName;
        this.weight = weight;
        this.scores = new ArrayList<>();
        nextId++;
    }

    /**
     * Calculates the average of the scores, null scores are ignored
     * @return the average, or 0 if there are no scores
     */
    public double calcAssignmentAvg() {
        double sum = 0;
        int count = 0;

        for (Integer score : scores) {
            if (score != null) {
                sum += score;
                count++;
            }
        }

        if (count == 0) {
            return 0;
        }

        return sum / count;
    }

    /**
     * Generates a random score for every student of the assignment
     */
    public void generateRandomScore() {
        Random random = new Random();

        for (int i = 0; i < scores.size(); i++) {
            int num = random.nextInt(11);
            int score;

            if (num == 0) {
                score = random.nextInt(0, 60);
            } else if (num <= 2) {
                score = random.nextInt(60, 70);
            } else if (num <= 4) {
                score = random.nextInt(70, 80);
            } else if (num <= 8) {
                score = random.nextInt(80, 90);
            } else {
                score = random.nextInt(90, 101);
            }

            scores.set(i, score);
        }
    }

    @Override
    public String toString() {
        return String.format("Assignment{assignmentId=%s, assignmentName=%s, weight=%.1f}",
                assignmentId, assignmentName, weight);
    }
}