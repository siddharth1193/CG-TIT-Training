package day02;

public class LoanApproval {
    public static void main(String[] args) {

        int creditScore = 780;
        double annualIncome = 900000;
        double debtRatio = 32;

        String decision;

        if (creditScore < 600) {
            decision = "Rejected";
        } 
        else {
            if (creditScore >= 750) {
                if (debtRatio <= 40) {
                    decision = "Approved (Prime 9.0%)";
                } else {
                    decision = "Manual Review";
                }
            } 
            else if (creditScore >= 600 && creditScore <= 749) {
                if (debtRatio <= 35 && annualIncome >= 400000) {
                    decision = "Approved (Standard 11.5%)";
                } else {
                    decision = "Manual Review";
                }
            } 
            else {
                decision = "Manual Review";
            }
        }

        System.out.println("Loan Decision: " + decision);
    }
}
