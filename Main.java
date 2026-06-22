// public class GradingSystem {
public static void main(String[] args) {
    int score = 84;
    if (score >= 90) {
        System.out.println("Grade: A");
    } else if (score >= 80) {
        System.out.println("Grade: B"); // Condition matches; block fires and exits.
    } else if (score >= 70) {
        System.out.println("Grade: C");
    } else {
        System.out.println("Grade: F (Remedial review required)");
    }
}
// }