public class Food {
    private String ad;
    private double kalori;
    private double protein;
    private double karbonhidrat;
    private double yag;

    public Food(String ad, double kalori, double protein, double karbonhidrat, double yag) {
        setAd(ad);
        setKalori(kalori);
        setProtein(protein);
        setKarbonhidrat(karbonhidrat);
        setYag(yag);
    }

    public String getAd() {
        return ad;
    }

    public double getKalori() {
        return kalori;
    }

    public double getProtein() {
        return protein;
    }

    public double getKarbonhidrat() {
        return karbonhidrat;
    }

    public double getYag() {
        return yag;
    }

    public void setAd(String ad) {
        if (ad == null || ad.isBlank()) {
            throw new IllegalArgumentException("bos yada anlamsiz bir isim koyulamaz!");
        } else {
            this.ad = ad;
        }
    }

    public void setKalori(double kalori) {
        if (kalori >= 0) {
            this.kalori = kalori;
        } else {
            throw new IllegalArgumentException("kalori degeri 0'dan kucuk olamaz!");
        }
    }

    public void setProtein(double protein) {
        if (protein >= 0) {
            this.protein = protein;
        } else {
            throw new IllegalArgumentException("protein degeri 0'dan kucuk olamaz!");
        }
    }

    public void setKarbonhidrat(double karbonhidrat) {
        if (karbonhidrat >= 0) {
            this.karbonhidrat = karbonhidrat;
        } else {
            throw new IllegalArgumentException("karbonhidrat degeri 0'dan kucuk olamaz!");
        }
    }

    public void setYag(double yag) {
        if (yag >= 0) {
            this.yag = yag;
        } else {
            throw new IllegalArgumentException("yag degeri 0'dan kucuk olamaz!");
        }
    }

    @Override
    public String toString() {
        return getAd() + " (kalori:" + getKalori() + ", protein:" + getProtein() + ", karbonhidrat:" + getKarbonhidrat()
                + ", yag:" + getYag() + ")";
    }

}
