import java.util.Objects;

public class Policy {
    private String policyNumber;
    private String clientName;
    private double basePremium;
    private int riskLevel;
    private double vehicleValue;
    private boolean hasAlarm;
    private boolean claimFreeClient;

    private static int createdPolicyCount = 0;
    private static final double ADMINISTRATIVE_FEE = 50.0;

    public Policy(String policyNumber, String clientName, double basePremium,
                  int riskLevel, double vehicleValue, boolean hasAlarm,
                  boolean claimFreeClient) {
        this.policyNumber = policyNumber;
        this.clientName = clientName;
        this.basePremium = basePremium;
        this.riskLevel = riskLevel;
        this.vehicleValue = vehicleValue;
        this.hasAlarm = hasAlarm;
        this.claimFreeClient = claimFreeClient;
        createdPolicyCount++;
    }

    public int getRiskLevel() {
        return riskLevel;
    }

    public String getPolicyNumber() {
        return policyNumber;
    }

    public String getClientName() {
        return clientName;
    }
    

    public static int getCreatedPolicyCount() {
        return createdPolicyCount;
    }

    public String getRiskSummary() {
        if (riskLevel <= 2) return "Low risk";
        if (riskLevel == 3) return "Medium risk";
        if (riskLevel == 4) return  "High risk";
        return "Very high risk";
    }

    public double calculateFinalPremium(){
        double premium = basePremium + ADMINISTRATIVE_FEE;

        premium += riskLevel * 120;

        if (vehicleValue > 60000)
            premium += 200;
        if (hasAlarm)
            premium *= 0.95;
        if(claimFreeClient)
            premium *= 0.9;
        if (premium < basePremium)
            premium = basePremium;
        return Math.round(premium * 100.0) / 100.0;
    }
    public double calculateRenewalPremium() {
        double current = calculateFinalPremium();
        double renewal = current;

        if (riskLevel == 4){
            renewal *= 1.10;
        } else if (riskLevel >5) {
            renewal *= 1.20;
        }
        if (vehicleValue > 60000)
            renewal += 150;
        if (claimFreeClient)
            renewal *= 0.92;
        if (hasAlarm)
            renewal *= 0.95;

        double min = current * 0.90;
        double max = current * 1.25;

        if (renewal < min) renewal = min;
        if (renewal > max) renewal = max;

        return Math.round(renewal * 100.0) / 100.0;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return  true;
        if (!(obj instanceof Policy)) return false;
        Policy policy = (Policy) obj;
        return Objects.equals(policyNumber, policy.policyNumber);
    }

    @Override
    public String toString() {
        return "Policy(" +
                "number: " + policyNumber +
                ", clients: " + clientName +
                ", finalPremium: " + calculateFinalPremium() +
                ", risk: " + riskLevel;
    }
}
