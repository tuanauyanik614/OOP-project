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
            throw new IllegalArgumentException("hedef kalori 0 veya 0 dan kucuk olamaz.");
        }
    }

    public void setHedefProtein(double hedefProtein) {
        if (hedefProtein >= 0) {
            this.hedefProtein = hedefProtein;
        } else {
            throw new IllegalArgumentException("hedef protein 0 dan kucuk olamaz.");
        }
    }

    public void setHedefKarbonhidrat(double hedefKarbonhidrat) {
        if (hedefKarbonhidrat >= 0) {
            this.hedefKarbonhidrat = hedefKarbonhidrat;
        } else {
            throw new IllegalArgumentException("hedef karbonhidrat 0 dan kucuk olamaz.");
        }
    }

    public void setHedefYag(double hedefYag) {
        if (hedefYag >= 0) {
            this.hedefYag = hedefYag;
        } else {
            throw new IllegalArgumentException("hedef yag 0 dan kucuk olamaz.");
        }
    }

    @Override
    public String toString() {
        return "(hedef kalori:" + getHedefKalori() + ", hedef protein:" + getHedefProtein() + ", hedef karbonhidrat:"
                + getHedefKarbonhidrat() + ", hedef yag:" + getHedefYag() + ")";
    }

}
