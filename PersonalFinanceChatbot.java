 import java.util.*;

public class PersonalFinanceChatbot {

    // User profile class
    static class UserProfile {
        String name;
        int age;
        double income;
        double expenses;
        double savings;
        double debt;
        String riskTolerance;
        String taxRegime;
    }

    // Simple advisor methods
    static class SavingsAdvisor {
        static String getAdvice(UserProfile user) {
            double emergencyFund = user.expenses * 6;
            double surplus = user.income - user.expenses;

            StringBuilder sb = new StringBuilder();
            sb.append("\n--- Savings Advice ---\n");
            sb.append("Emergency fund target: " + emergencyFund + "\n");
            sb.append("Current savings: " + user.savings + "\n");
            sb.append("Surplus (Income - Expenses): " + surplus + "\n");
            sb.append("Follow 50/30/20 rule: 50% needs, 30% wants, 20% savings.\n");
            if (user.debt > 0) {
                sb.append("You have debt. Prioritize repayment before heavy investments.\n");
            }
            return sb.toString();
        }
    }

    static class InvestmentAdvisor {
        static String getAdvice(UserProfile user) {
            String allocation;
            switch (user.riskTolerance.toUpperCase()) {
                case "LOW": allocation = "40% Equity, 50% Debt, 10% Gold"; break;
                case "HIGH": allocation = "80% Equity, 15% Debt, 5% Gold"; break;
                default: allocation = "60% Equity, 35% Debt, 5% Gold";
            }
            return "\n--- Investment Advice ---\nRecommended Allocation: " + allocation +
                   "\nStart with SIPs, diversify, and rebalance yearly.";
        }

        static String sipProjection(double monthly, double rate, int years) {
            double r = rate / 100 / 12;
            int n = years * 12;
            double futureValue = monthly * (Math.pow(1 + r, n) - 1) / r * (1 + r);
            return "\nSIP Projection (" + years + " years @ " + rate + "%):\nFuture Value = " + String.format("%.2f", futureValue);
        }
    }

    static class TaxEstimator {
        static String estimate(UserProfile user) {
            double annual = user.income * 12;
            double tax = 0;
            // Simple India old regime example
            if (annual <= 250000) tax = 0;
            else if (annual <= 500000) tax = (annual - 250000) * 0.05;
            else if (annual <= 1000000) tax = 12500 + (annual - 500000) * 0.20;
            else tax = 112500 + (annual - 1000000) * 0.30;

            return "\n--- Tax Estimate ---\nAnnual Income: " + annual + "\nApprox Tax: " + tax;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        UserProfile user = new UserProfile();

        System.out.println("Welcome to Personal Finance Chatbot");
        System.out.print("Enter your name: ");
        user.name = sc.nextLine();
        System.out.print("Age: ");
        user.age = sc.nextInt();
        System.out.print("Monthly Income: ");
        user.income = sc.nextDouble();
        System.out.print("Monthly Expenses: ");
        user.expenses = sc.nextDouble();
        System.out.print("Current Savings: ");
        user.savings = sc.nextDouble();
        System.out.print("Debt (if any): ");
        user.debt = sc.nextDouble();
        sc.nextLine(); // consume newline
        System.out.print("Risk Tolerance (Low/Medium/High): ");
        user.riskTolerance = sc.nextLine();

        // Menu loop
        while (true) {
            System.out.println("\nChoose an option:");
            System.out.println("1. Savings Advice");
            System.out.println("2. Investment Advice");
            System.out.println("3. SIP Projection");
            System.out.println("4. Tax Estimate");
            System.out.println("5. Exit");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println(SavingsAdvisor.getAdvice(user));
                    break;
                case 2:
                    System.out.println(InvestmentAdvisor.getAdvice(user));
                    break;
                case 3:
                    System.out.print("Monthly SIP amount: ");
                    double monthly = sc.nextDouble();
                    System.out.print("Expected annual return (%): ");
                    double rate = sc.nextDouble();
                    System.out.print("Years: ");
                    int years = sc.nextInt();
                    System.out.println(InvestmentAdvisor.sipProjection(monthly, rate, years));
                    break;
                case 4:
                    System.out.println(TaxEstimator.estimate(user));
                    break;
                case 5:
                    System.out.println("Goodbye!");
                    return;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }
}
    

