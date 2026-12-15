import java.util.ArrayList;
import java.util.Scanner;

public class Profile {

    // static so the lists stay the same every time the menu is opened, and wms can find the users
    static ArrayList<Kisi_bilgi> Uye = new ArrayList<>();
    static ArrayList<Kisi_bilgi> eskiUye = new ArrayList<>();
    static Scanner gir = wms.input;   // one Scanner for the whole program

    // smallest ID that no current member is using (same as workout IDs)
    static int bosIdBul(){
        int yeniId = 1;
        boolean kullaniliyor = true;
        while (kullaniliyor){
            kullaniliyor = false;
            for (Kisi_bilgi x : Uye) {
                if(x.getId() == yeniId){
                    kullaniliyor = true;
                }
            }
            if(kullaniliyor){
                yeniId++;
            }
        }
        return yeniId;
    }

    static void eskiUyeleriGoruntule(ArrayList<Kisi_bilgi> Uye){
        if(Uye.isEmpty()){
            System.out.println("Old member list is empty!");
        }else{
            for (Kisi_bilgi x : Uye) {
                System.out.println("ID: "+x.getId()+"\nName:  "+x.getAd()+"\nSurname:  "+x.getSoyad()+
                "\nPhone:  "+x.getTelefon()+"\nAge:  "+x.getYas()+"\nWeight:  "+x.getKilo()+"\nHeight:  "+x.getBoy());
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
            System.out.println("Please enter letters only!");
        }
    }
    static int intOku(Scanner gir , String mesaj){
        while(true){
            System.out.println(mesaj);
            try {
                return Integer.parseInt(gir.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a whole number!");

            }
        }
    }
    static double doubleOku(Scanner gir , String mesaj){
        while(true){
            System.out.println(mesaj);
            try {
                return Double.parseDouble(gir.nextLine().trim().replace(",", "."));
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number!");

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
            System.out.println("Phone number must have exactly 11 digits!");
        }
    }

    public static void main(String[] args) {

        while(true){
            System.out.println("\n=== Profiles ===\n1) ADD\n2) DELETE\n3) SHOW INFO\n4) UPDATE\n5) SHOW OLD MEMBERS\n6) BACK");
            int sec = intOku(gir, "Your choice: ");
            switch (sec) {
                case 1:

                    String ad = metinOku(gir, "NAME: ");
                    String soyad = metinOku(gir, "SURNAME: ");
                    String tel = telefonOku(gir, "PHONE: ");
                    int yas1 = intOku(gir, "AGE: ");
                    double kilo = doubleOku(gir, "WEIGHT: ");
                    double boy = doubleOku(gir, "HEIGHT: ");

                    Kisi_bilgi u = new Kisi_bilgi(bosIdBul(),ad,soyad,tel,yas1,kilo,boy);
                    Uye.add(u);
                    System.out.println("Member added! ID: " + u.getId());

                        break;
                case 2:
                    int istenilen = intOku(gir, "Enter the ID of the member you want to delete: ");

                    if(Uye.isEmpty()){
                        System.out.println("Member list is empty!");
                    }else{
                        Kisi_bilgi silinecek = null;
                        for (Kisi_bilgi x : Uye) {
                            if(x.getId() == istenilen){
                                silinecek = x;
                            }
                        }
                        if(silinecek != null){
                            Uye.remove(silinecek);
                            eskiUye.add(silinecek);   // keep it in the old members list
                            System.out.println("Member deleted.");
                        }else{
                            System.out.println("Member not found!");
                        }
                    }
                    break;
                case 3:
                    int verilen = intOku(gir,"Enter the member's ID: " );
                    if(Uye.isEmpty()){
                        System.out.println("Member list is empty!");
                    }else{
                        boolean bulundu = false;
                         for (Kisi_bilgi x : Uye) {
                            if(x.getId() == verilen){
                                System.out.println("ID: "+x.getId()+"\nName:  "+x.getAd()+"\nSurname:  "+x.getSoyad()+
                            "\nPhone:  "+x.getTelefon()+"\nAge:  "+x.getYas()+"\nWeight:  "+x.getKilo()+"\nHeight:  "+x.getBoy());
                                bulundu = true;
                            }
                        }
                        if(!bulundu){
                            System.out.println("Member not found!");
                        }
                    }
                    break;

                case 4://update
                    int id1 = intOku(gir, "Enter the ID you want to update: ");
                    boolean bulundu2 = false;
                    for (Kisi_bilgi y : Uye) {
                        if(y.getId() == id1){
                            bulundu2 = true;
                            int sec2 = intOku(gir, "Choose what to update: 1) NAME , 2) SURNAME , 3) PHONE , 4) WEIGHT , 5) HEIGHT , 6) AGE");
                            switch (sec2) {
                                case 1:
                                    String isim = metinOku(gir, "New name: ");
                                    y.setAd(isim);
                                    break;
                                case 2:
                                    String soy = metinOku(gir, "New surname: ");
                                    y.setSoyad(soy);
                                    break;
                                case 3:
                                    String tfn = telefonOku(gir, "New phone number: ");
                                    y.setTelefon(tfn);
                                    break;
                                case 4:
                                    double kg = doubleOku(gir, "New weight: ");
                                    y.setKilo(kg);
                                    break;
                                case 5:
                                    double boy2 = doubleOku(gir, "New height: ");
                                    y.setBoy(boy2);
                                    break;
                                case 6:
                                    int yas2 = intOku(gir, "New age: ");
                                    y.setYas(yas2);
                                    break;
                                default:
                                    System.out.println("Please enter a valid number!");
                                    break;
                            }
                        }
                    }
                    if(!bulundu2){
                        System.out.println("Member not found!");
                    }
                    break;
                    case 5:
                        eskiUyeleriGoruntule(eskiUye);
                        break;
                    case 6:
                        return;   // back to the main menu (no System.exit, so the program keeps running)
                    default:
                        System.out.println("Please enter a valid number!");
                            break;
            }
        }
    }
}
