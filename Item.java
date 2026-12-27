// hareket ve Food icin ortak ust sinif
public abstract class Item {

    protected String ad;

    public Item(String ad) {
        this.ad = ad;
    }

    public String getAd() {
        return ad;
    }

    // her alt sinif kendi bilgisini yazar
    public abstract String bilgi();
}
