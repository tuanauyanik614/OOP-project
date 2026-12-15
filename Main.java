package proje;
import java.util.ArrayList;
import java.util.Scanner;

public class Main extends Kisi_bilgi {
    static void eskiUyeleriGoruntule(ArrayList<Kisi_bilgi> Uye){
        if(Uye.isEmpty()){
            System.out.println("Eski üye listesi boş !");
        }else{
            for (Kisi_bilgi x : Uye) {
                System.out.println("ID: "+x.getId()+"\nİsim:  "+x.getAd()+"\nSoyisim:  "+x.getSoyad()+
                "\nTelefon:  "+x.getTelefon()+"\nKilo:  "+x.getKilo()+"\nBoy:  "+x.getBoy());
            }
        }
    }
    static String metinOku(Scanner gir , String mesaj){
        while(true){
            System.out.println(mesaj);
            String s = gir.nextLine().trim();
            if(!s.isEmpty() && s.matches("[a-zA-ZçÇğĞıİöÖşŞüÜ]+")){
                return s;
            }
            System.out.println("Sadece harf giriniz !");
        }
    }
    static int intOku(Scanner gir , String mesaj){
        while(true){
            System.out.println(mesaj);
            try {
                return Integer.parseInt(gir.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Sadece tam sayı giriniz !");

            }
        }
    }
    static double doubleOku(Scanner gir , String mesaj){
        while(true){
            System.out.println(mesaj);
            try {
                return Double.parseDouble(gir.nextLine().trim().replace(",", "."));
            } catch (NumberFormatException e) {
                System.out.println("Sadece sayı giriniz !");

            }
        }
    }

    static String telefonOku(Scanner gir , String mesaj){
        while(true){
            System.out.println(mesaj);
            String s = gir.nextLine().trim();
            if(!s.isEmpty() && s.matches("\\d{11}")){
                return s;
            }
            System.out.println("Telefon sadece rakamlardan oluşmalıdır ve 11 rakam içermelidir !");
        }
    }

    public static void main(String[] args) {
        
        ArrayList<Kisi_bilgi> Uye = new ArrayList<>();
        ArrayList<Kisi_bilgi> eskiUye = new ArrayList<>();
        int id = 1;
        Scanner gir = new Scanner(System.in);
        

        while(true){
            System.out.println("Yapmak istediğiniz işlemi seçiniz:\n1)EKLE\n2)SİL\n3)BİLGİLERİ GÖSTER\n4)GÜNCELLE\n5)ESKİ ÜYELERİ GÖRÜNTÜLE\n6)ÇIKIŞ");            gir.nextLine();
            int sec = intOku(gir, "Seçiminiz : ");
            switch (sec) {
                case 1:

                    String ad = metinOku(gir, "İSİM: ");
                    String soyad = metinOku(gir, "SOYİSİM: ");
                    String tel = telefonOku(gir, "TELEFON: ");
                    int yas1 = intOku(gir, "YAŞ : ");
                    double kilo = doubleOku(gir, "KİLO : ");
                    double boy = doubleOku(gir, "BOY : ");

                    gir.nextLine();

                    Kisi_bilgi u = new Kisi_bilgi(id++,ad,soyad,tel,yas1,kilo,boy);
                    Uye.add(u);
                    System.out.println("Üye eklendi!");
                    
                        break;
                case 2:
                    int istenilen = intOku(gir, "Silmek istediğiniz üyenin id numarasını yazınız: ");
                    
                    if(Uye.isEmpty()){
                        System.out.println("Üye listesi boş !");
                    }else{
                        boolean silindi = Uye.removeIf(x -> x.getId() == istenilen);//removeif istenilen id i listede arar  
                        if(silindi){
                            System.out.println("Üye silindi.");
                        }else{
                            System.out.println("Üye listede yok!");
                        }
                    }
                    break;
                case 3:
                    int verilen = intOku(gir,"İstediğiniz üyenin id numarasını giriniz :" );
                    if(Uye.isEmpty()){
                        System.out.println("Üye listesi boş !");
                    }else{
                         for (Kisi_bilgi x : Uye) {
                            if(x.getId() == verilen){
                                System.out.println("ID: "+x.getId()+"\nİsim:  "+x.getAd()+"\nSoyisim:  "+x.getSoyad()+
                            "\nTelefon:  "+x.getTelefon()+"\nKilo:  "+x.getKilo()+"\nBoy:  "+x.getBoy());
                                
                }else{
                    System.out.println("Üye listede yok!");
                }
            }                           
        }       break;

                case 4://güncelle
                    int id1 = intOku(gir, "Güncellemek istediğiniz id : ");
                    for (Kisi_bilgi y : Uye) {
                        if(y.getId() == id1){
                            System.out.println("Güncellemek istediğiniz bölümü seçiniz : 1)İSİM , 2) SOYİSİM , 3)TELEFON , 4)KİLO , 5)BOY , 6)ÜCRET , 7)SÜRE");
                            int sec2 = gir.nextInt();
                            gir.nextLine();
                            switch (sec2) {
                                case 1:
                                    String isim = metinOku(gir, "Yenis isim : ");
                                    y.setAd(isim);
                                    break;
                                case 2:
                                    String soy = metinOku(gir, "Yeni soyisim : ");
                                    y.setSoyad(soy);
                                    break;
                                case 3:
                                    String tfn = telefonOku(gir, "Yeni numara : ");
                                    y.setTelefon(tfn);
                                    break;
                                case 4:
                                    double kg = doubleOku(gir, "Yeni kilo : ");
                                    y.setKilo(kg);
                                    break;
                                case 5:
                                    double boy2 = doubleOku(gir, "Yeni boy : ");
                                    y.setBoy(boy2);
                                    break;
                                default:
                                    System.out.println("Geçerli sayıları giriniz !");
                                    break;
                            }
                        }
                        if(y.getId() != id1){
                            System.out.println("Üye listede yok!");
                        }
                    }
                    break;
                    case 5:
                        eskiUyeleriGoruntule(Uye);
                        break;
                    case 6:
                        gir.close();
                        System.exit(0);
                        break;
                    default:
                        System.out.println("Geçerli sayıları giriniz !");
                            break;
            }
        }
    }
}
