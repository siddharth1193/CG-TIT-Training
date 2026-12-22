public class UniversityScore {
    public static void main(String[] args) {

        int m1 = 92, m2 = 88, m3 = 90;

        int total = m1 + m2 + m3;

        double percentage = total / 3.0;
        double score = percentage / 10.0;

        int lowest = Math.min(m1, Math.min(m2, m3));

        String standing;

        if (lowest < 40) {
            standing = "Fail";
        }
        else if (score >= 8.5 && lowest >= 50) {
            standing = "First Division with Distinction";
        }
        else if (score >= 6.0) {
            standing = "First Division";
        }
        else if (score >= 4.0) {
            standing = "Pass";
        }
        else {
            standing = "Fail";
        }

        System.out.println("Percentage: " + percentage + "%");
        System.out.println("10-Point Score: " + score);
        System.out.println("Academic Standing: " + standing);
    }
}
