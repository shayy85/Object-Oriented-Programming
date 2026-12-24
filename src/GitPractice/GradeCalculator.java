package GitPractice;

public class GradeCalculator {
    public double calculateAverage(double[] grades) {
        if (grades == null || grades.length == 0) {
            return 0.0;
        }
        double sum = 0;
        for (double grade : grades) {
            sum += grade;
        }
        return sum / grades.length;
    }
}