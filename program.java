import java.util.ArrayList;
import java.util.Scanner;

public class program {

    public static void manageProgram(ArrayList<hareket> program, Scanner input) {

        while (true) {
            try {
                System.out.println("\n--- PROGRAM ---");
                System.out.println("-1 - Go Back");
                System.out.println("0 - View Program");

                for (int i = 0; i < program.size(); i++) {
                    System.out.println((i + 1) + " - " + program.get(i).ad);
                }
                System.out.print("Your choice: ");
                int secim = input.nextInt();

                if (secim == -1) {
                    break;
                } else if (secim == 0) {
                    if (program.isEmpty()) {
                        System.out.println("There are no exercises in the program yet!");
                    } else {
                        System.out.println("\n--- MY PROGRAM ---");
                        for (int i = 0; i < program.size(); i++) {
                            hareket h = program.get(i);

                            String agirlikYazi = (h.agirlik == 0) ? "-" : (h.agirlik + " kg");
                            String tekrarYazi = (h.tekrar == 0) ? "-" : String.valueOf(h.tekrar);
                            String setYazi = (h.set == 0) ? "-" : String.valueOf(h.set);

                            System.out.println((i + 1) + ". " + h.ad + " | Weight: " + agirlikYazi + " | Reps: " + tekrarYazi + " | Sets: " + setYazi);
                        }
                    }
                } else if (secim >= 1 && secim <= program.size()) {
                    hareket secilen = program.get(secim - 1);

                    while (true) {
                        System.out.println("\n--- " + secilen.ad.toUpperCase() + " ---");
                        System.out.println("-1 - Go Back");
                        System.out.println("1 - Add/Change Weight");
                        System.out.println("2 - Add/Change Reps");
                        System.out.println("3 - Add/Change Sets");
                        System.out.println("4 - History");
                        System.out.print("Your choice: ");
                        int islem = input.nextInt();

                        if (islem == -1) {
                            break;
                        } else if (islem == 1) {
                            System.out.print("Enter new weight (kg): ");
                            double yeniagirlik = input.nextDouble();
                            if (yeniagirlik <= 0) {
                                throw new IllegalArgumentException("Weight cannot be 0 or negative!");
                            }
                            if (secilen.agirlik == 0) {
                                secilen.ilkagirlik = yeniagirlik;
                                secilen.agirlik = yeniagirlik;
                                System.out.println("Initial weight added: " + yeniagirlik + " kg");
                            } else {
                                System.out.println("Current weight (" + secilen.agirlik + " kg) updated.");
                                secilen.agirlik = yeniagirlik;
                            }
                        } else if (islem == 2) {
                            System.out.print("Enter new rep count: ");
                            int yeniTekrar = input.nextInt();
                            if (yeniTekrar <= 0) {
                                throw new IllegalArgumentException("Rep count cannot be 0 or negative!");
                            }
                            if (secilen.tekrar == 0) {
                                secilen.ilktekrar = yeniTekrar;
                                secilen.tekrar = yeniTekrar;
                                System.out.println("Initial rep count added: " + yeniTekrar);
                            } else {
                                System.out.println("Current rep count (" + secilen.tekrar + ") updated.");
                                secilen.tekrar = yeniTekrar;
                            }
                        } else if (islem == 3) {
                            System.out.print("Enter new set count: ");
                            int yeniSet = input.nextInt();
                            if (yeniSet <= 0) {
                                throw new IllegalArgumentException("Set count cannot be 0 or negative!");
                            }
                            if (secilen.set == 0) {
                                secilen.ilkset = yeniSet;
                                secilen.set = yeniSet;
                                System.out.println("Initial set count added: " + yeniSet);
                            } else {
                                System.out.println("Current set (" + secilen.set + ") updated.");
                                secilen.set = yeniSet;
                            }
                        } else if (islem == 4) {
                            System.out.println("\n--- " + secilen.ad + " HISTORY (INITIAL VALUES) ---");
                            System.out.println("Initial Weight: " + (secilen.ilkagirlik == 0 ? "Not added yet" : secilen.ilkagirlik + " kg"));
                            System.out.println("Initial Reps: " + (secilen.ilktekrar == 0 ? "Not added yet" : secilen.ilktekrar));
                            System.out.println("Initial Sets: " + (secilen.ilkset == 0 ? "Not added yet" : secilen.ilkset));
                        } else {
                            throw new IllegalArgumentException("Invalid action! Please select one of the numbers in the menu.");
                        }
                    }
                } else {
                    throw new IllegalArgumentException("Invalid choice! Please enter one of the numbers from the list.");
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Error: Please enter numbers only!");
                input.nextLine();
            }
        }
    }
}
// GitHub test