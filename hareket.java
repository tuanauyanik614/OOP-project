public class hareket extends Item {
    private double agirlik = 0 ; //Başta 0 alıyoruz
    private double ilkagirlik = 0 ; //Eklemeden görüntülemeye çalışırsak 0 göstersin diye
    private int tekrar = 0 ;
    private int ilktekrar = 0 ;
    private int set = 0 ;
    private int ilkset = 0 ;

    public hareket(String ad) {
        super(ad);
    }

    // kopya icin (history)
    public hareket(hareket h) {
        super(h.ad);
        this.agirlik = h.agirlik;
        this.ilkagirlik = h.ilkagirlik;
        this.tekrar = h.tekrar;
        this.ilktekrar = h.ilktekrar;
        this.set = h.set;
        this.ilkset = h.ilkset;
    }

    public double getAgirlik() { return agirlik; }
    public void setAgirlik(double agirlik) { this.agirlik = agirlik; }

    public double getIlkagirlik() { return ilkagirlik; }
    public void setIlkagirlik(double ilkagirlik) { this.ilkagirlik = ilkagirlik; }

    public int getTekrar() { return tekrar; }
    public void setTekrar(int tekrar) { this.tekrar = tekrar; }

    public int getIlktekrar() { return ilktekrar; }
    public void setIlktekrar(int ilktekrar) { this.ilktekrar = ilktekrar; }

    public int getSet() { return set; }
    public void setSet(int set) { this.set = set; }

    public int getIlkset() { return ilkset; }
    public void setIlkset(int ilkset) { this.ilkset = ilkset; }

    @Override
    public String bilgi() {
        String agirlikYazi = (agirlik == 0) ? "-" : (agirlik + " kg");
        String tekrarYazi = (tekrar == 0) ? "-" : String.valueOf(tekrar);
        String setYazi = (set == 0) ? "-" : String.valueOf(set);
        return ad + " | Weight: " + agirlikYazi + " | Reps: " + tekrarYazi + " | Sets: " + setYazi;
    }
}
