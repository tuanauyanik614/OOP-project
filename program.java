
import java.util.ArrayList;
import java.util.Scanner;

public class program{

 public static void main(String[] args){

    Scanner input = new Scanner(System.in);
    ArrayList<hareket> program = new ArrayList<>();
    program.add(new hareket("Leg Raise"));
    program.add(new hareket("Shoulder Press"));
    program.add(new hareket("Chest Press"));


    while (true) {
    try{
    
    System.out.println("\n--- PROGRAM ---");
    System.out.println("-1 - Geri Git");
    System.out.println("0 - Programi Görüntüle");

    for(int i = 0; i < program.size(); i++) {
    System.out.println((i+1) + "-" + program.get(i).ad) ;
    }
    System.out.println("Seciminiz");
    int secim = input.nextInt();
    if(secim == -1) {
        break;
    }

        else if(secim == 0){
        if (program.isEmpty()) {
        System.out.println("Programda henüz hic hareket yok!");
    } else {
        System.out.println("\n--- PROGRAMIM ---");
        for (int i = 0; i < program.size(); i++) {
            hareket h = program.get(i);

            String agirlikYazi = (h.agirlik == 0) ? "-" : (h.agirlik + " kg");
            String tekrarYazi = (h.tekrar == 0) ? "-" : String.valueOf(h.tekrar);
            String setYazi = (h.set == 0) ? "-" : String.valueOf(h.set);

            System.out.println((i + 1) + ". " + h.ad + " | Agirlik: " + agirlikYazi + " | Tekrar: " + tekrarYazi + " | Set: " + setYazi);
        }
            } 
   }
   else if (secim >= 1 && secim <= program.size()) {
            hareket secilen = program.get(secim - 1);

            while (true) {
                System.out.println("\n--- " + secilen.ad.toUpperCase() + " ---");
                System.out.println("-1 - Geri Git");
                System.out.println("1 - Agirlik Ekle/Değiştir");
                System.out.println("2 - Tekrar Ekle/Değiştir");
                System.out.println("3 - Set Ekle/Değiştir");
                System.out.println("4 - Geçmiş");
                System.out.print("Seçiminiz: ");
                int islem = input.nextInt();

                if (islem == -1) {
                    break;
                } else if (islem == 1) {
                    System.out.print("Yeni agirligi girin (kg): ");
                    double yeniagirlik = input.nextDouble();
                    if (yeniagirlik <= 0) {
                        throw new IllegalArgumentException("Ağırlık 0 veya negatif olamaz!");
                    }
                    if (secilen.agirlik == 0) {
                        secilen.ilkagirlik = yeniagirlik;
                        secilen.agirlik = yeniagirlik;
                        System.out.println("İlk agirlik eklendi: " + yeniagirlik + " kg");
                    } else {
                        System.out.println("Mevcut agirlik (" + secilen.agirlik + " kg) güncellendi.");
                        secilen.agirlik = yeniagirlik;
                    }
                } else if (islem == 2) {
                    System.out.print("Yeni tekrar sayisini girin: ");
                    int yeniTekrar = input.nextInt();
                    if (yeniTekrar <= 0) {
                        throw new IllegalArgumentException("Tekrar sayisi 0 veya negatif olamaz!");
                    }
                    if (secilen.tekrar == 0) {
                        secilen.ilktekrar = yeniTekrar;
                        secilen.tekrar = yeniTekrar;
                        System.out.println("İlk tekrar sayisi eklendi: " + yeniTekrar);
                    } else {
                        System.out.println("Mevcut tekrar (" + secilen.tekrar + ") güncellendi.");
                        secilen.tekrar = yeniTekrar;
                    }
                } else if (islem == 3) {
                    System.out.print("Yeni set sayisini girin: ");
                    int yeniSet = input.nextInt();
                    if (yeniSet <= 0) {
                        throw new IllegalArgumentException("Set sayisi 0 veya negatif olamaz!");
                    }
                    if (secilen.set == 0) {
                        secilen.ilkset = yeniSet;
                        secilen.set = yeniSet;
                        System.out.println("İlk set sayisi eklendi: " + yeniSet);
                    } else {
                        System.out.println("Mevcut set (" + secilen.set + ") güncellendi.");
                        secilen.set = yeniSet;
                    }
                } else if (islem == 4) {
                    System.out.println("\n--- " + secilen.ad + " GEÇMİŞ (İLK DEĞERLER) ---");
                    System.out.println("İlk Agirlik: " + (secilen.ilkagirlik == 0 ? "Henüz eklenmedi" : secilen.ilkagirlik + " kg"));
                    System.out.println("İlk Tekrar: " + (secilen.ilktekrar == 0 ? "Henüz eklenmedi" : secilen.ilktekrar));
                    System.out.println("İlk Set: " + (secilen.ilkset == 0 ? "Henüz eklenmedi" : secilen.ilkset));
                } else {
                    throw new IllegalArgumentException("Lutfen menüdeki sayilardan birini seçin.");
                }
            }
        }else {
            throw new IllegalArgumentException("Lutfen listedeki numaralardan birini girin.");
        }
    } catch (IllegalArgumentException e) {
        System.out.println("Hata: " + e.getMessage());
    } catch (Exception e) {
        System.out.println("Hata: Lütfen sadece sayi giriniz!");
        input.nextLine();
    }
}

  }  
  
 }
 
