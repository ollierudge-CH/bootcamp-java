package uk.gov.ch.training;

public class CompanyClassification {

    private static final int[] MICRO_LIMITS = {1000000, 500000, 10};
    private static final int[] SMALL_LIMITS = {15000000, 7500000, 50};
    private static final int[] MEDIUM_LIMITS = {54000000, 27000000, 250};

    public static String companyClassification(int[] company) {
        if(company == null || company.length !=3){
            throw new IllegalArgumentException("Company array must have exactly 3 elements");
        }

        if (thresholdCheck(company, MICRO_LIMITS)) {
            return "Micro";
        } else if (thresholdCheck(company, SMALL_LIMITS)) {
            return "Small";
        } else if (thresholdCheck(company, MEDIUM_LIMITS)) {
            return "Medium";
        } else {
            return "Large";
        }
    }

    public static boolean thresholdCheck(int[] company, int[] threshold){
        int thresholdsMet = 0;
        for (int i = 0; i < company.length; i++) {
            if (company[i] <= threshold[i]) {
                thresholdsMet++;
            }
        }
        return thresholdsMet >= 2;
    }

}
