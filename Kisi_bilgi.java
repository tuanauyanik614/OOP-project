import java.util.ArrayList;

public class Kisi_bilgi {
    private int id;
    private String ad;
    private String soyad;
    private String telefon;
    private int yas;
    private double kilo;
    private double boy;
    private wms workouts = new wms();
    private NutritionGoal nutritionGoal = null;
    private ArrayList<Food> eatenToday = new ArrayList<>();
    
    

    public Kisi_bilgi(int id, String ad, String soyad, String telefon, int yas, double kilo, double boy) {
        this.id = id;
        this.ad = ad;
        this.soyad = soyad;
        this.telefon = telefon;
        this.yas = yas;
        this.kilo = kilo;
        this.boy = boy;
    }

    public wms getWorkouts(){
        return workouts;
    }

    public NutritionGoal getNutritionGoal(){
        return nutritionGoal;
    }

    public void setNutritionGoal(NutritionGoal nutritionGoal){
        this.nutritionGoal = nutritionGoal;
    }

    public ArrayList<Food> getEatenToday(){
        return eatenToday;
    }

    public int getId(){
        return id;
    }
    public void setId(int id){
        this.id = id;
    }

    public String getAd() {
        return ad;
    }

    public void setAd(String ad) {
        this.ad = ad;
    }

    public String getSoyad() {
        return soyad;
    }

    public void setSoyad(String soyad) {
        this.soyad = soyad;
    }

    public String getTelefon() {
        return telefon;
    }

    public void setTelefon(String telefon) {
        this.telefon = telefon;
    }

    public double getKilo() {
        return kilo;
    }

    public void setKilo(double kilo) {
        this.kilo = kilo;
    }

    public double getBoy() {
        return boy;
    }

    public void setBoy(double boy) {
        this.boy = boy;
    }

    public int getYas() {
        return yas;
    }

    public void setYas(int yas) {
        this.yas = yas;
    }

    

    
    
}
