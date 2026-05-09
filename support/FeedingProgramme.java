package farming.support;

/**
 * Defines the feeding schedule for a livestock zone.
 */
public class FeedingProgramme {
    private String feedType;
    private double quantityPerMeal;
    private int mealsPerDay;

    public FeedingProgramme(String feedType, double quantityPerMeal, int mealsPerDay) {
        if (feedType == null || feedType.isBlank())
            throw new IllegalArgumentException("Feed type cannot be empty.");
        if (quantityPerMeal <= 0)
            throw new IllegalArgumentException("Quantity per meal must be positive.");
        if (mealsPerDay <= 0)
            throw new IllegalArgumentException("Meals per day must be positive.");
        this.feedType = feedType;
        this.quantityPerMeal = quantityPerMeal;
        this.mealsPerDay = mealsPerDay;
    }

    public String getFeedType() { return feedType; }
    public double getQuantityPerMeal() { return quantityPerMeal; }
    public int getMealsPerDay() { return mealsPerDay; }

    public void setFeedType(String feedType) {
        if (feedType == null || feedType.isBlank())
            throw new IllegalArgumentException("Feed type cannot be empty.");
        this.feedType = feedType;
    }

    public void setQuantityPerMeal(double quantityPerMeal) {
        if (quantityPerMeal <= 0)
            throw new IllegalArgumentException("Quantity per meal must be positive.");
        this.quantityPerMeal = quantityPerMeal;
    }

    public void setMealsPerDay(int mealsPerDay) {
        if (mealsPerDay <= 0)
            throw new IllegalArgumentException("Meals per day must be positive.");
        this.mealsPerDay = mealsPerDay;
    }

    /** Returns total daily feed quantity in kg. */
    public double dailyTotal() {
        return quantityPerMeal * mealsPerDay;
    }

    @Override
    public String toString() {
        return String.format("FeedingProgramme{feedType='%s', %.2f kg x %d meals/day (%.2f kg/day)}",
                feedType, quantityPerMeal, mealsPerDay, dailyTotal());
    }
}
