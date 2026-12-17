public class NutritionGoal {
    private double hedefKalori;
    private double hedefProtein;
    private double hedefKarbonhidrat;
    private double hedefYag;

    public NutritionGoal(double hedefKalori, double hedefProtein, double hedefKarbonhidrat, double hedefYag) {
        setHedefKalori(hedefKalori);
        setHedefProtein(hedefProtein);
        setHedefKarbonhidrat(hedefKarbonhidrat);
        setHedefYag(hedefYag);
    }

    public double getHedefKalori() {
        return hedefKalori;
    }

    public double getHedefProtein() {
        return hedefProtein;
    }

    public double getHedefKarbonhidrat() {
        return hedefKarbonhidrat;
    }

    public double getHedefYag() {
        return hedefYag;
    }

    public void setHedefKalori(double hedefKalori) {
        if (hedefKalori > 0) {
            this.hedefKalori = hedefKalori;
        } else {
            throw new IllegalArgumentException("Target calories must be bigger than 0.");
        }
    }

    public void setHedefProtein(double hedefProtein) {
        if (hedefProtein >= 0) {
            this.hedefProtein = hedefProtein;
        } else {
            throw new IllegalArgumentException("Target protein cannot be less than 0.");
        }
    }

    public void setHedefKarbonhidrat(double hedefKarbonhidrat) {
        if (hedefKarbonhidrat >= 0) {
            this.hedefKarbonhidrat = hedefKarbonhidrat;
        } else {
            throw new IllegalArgumentException("Target carbs cannot be less than 0.");
        }
    }

    public void setHedefYag(double hedefYag) {
        if (hedefYag >= 0) {
            this.hedefYag = hedefYag;
        } else {
            throw new IllegalArgumentException("Target fat cannot be less than 0.");
        }
    }

    @Override
    public String toString() {
        return "(target calories:" + getHedefKalori() + ", target protein:" + getHedefProtein() + ", target carbs:"
                + getHedefKarbonhidrat() + ", target fat:" + getHedefYag() + ")";
    }

}
