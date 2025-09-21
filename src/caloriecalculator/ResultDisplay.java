package caloriecalculator;

public class ResultDisplay {
    public void displayResults(double bmr, double calorieNeeds) {
        System.out.printf("Your Basal Metabolic Rate (BMR) is: %.0f calories per day.%n", bmr);
        System.out.printf("Your estimated daily calorie needs are: %.0f calories per day.%n", calorieNeeds);

        System.out.printf("➡ To lose ~0.5 kg per week: %.0f calories per day.%n", calorieNeeds - 500);
        System.out.printf("➡ To gain ~0.5 kg per week: %.0f calories per day.%n", calorieNeeds + 500);
    }
}
