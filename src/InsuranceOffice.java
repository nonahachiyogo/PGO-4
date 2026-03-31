import java.util.ArrayList;

public class InsuranceOffice {
    private String name;
    private ArrayList<Policy> policies;

    public InsuranceOffice(String name) {
        this.name = name;
        this.policies = new ArrayList<>();
    }

    public void addPolicy(Policy p1) {
        policies.add(p1);
    }

    public void printReport() {
        System.out.println("===== REPORT: " + name + " ====");
        for (Policy p : policies)
            System.out.println(p);
    }

    public double calculateTotalPremium() {
        double sum = 0;
        for (Policy p : policies)
            sum += p.calculateFinalPremium();
        return sum;
    }

    public double calculateTotalRenewalForecast() {
        double sum = 0;
        for (Policy p : policies)
            sum += p.calculateRenewalPremium();
        return sum;
    }

    public int countHighRiskPolicies() {
        int count = 0;
        for (Policy p : policies){
            if (p.getRiskLevel() >= 4)
                count++;
        }
        return count;
    }

    public Policy findByNumber(String s) {
        for (Policy p : policies)
            if (p.getPolicyNumber().equals(s))
                return p;
        return null;
    }
}
