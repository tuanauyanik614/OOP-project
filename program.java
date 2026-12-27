import java.util.ArrayList;
import java.util.Scanner;

public class program {

    // sadece static metot var, nesne olusturulmuyor
    private program() {
    }

    public static void manageProgram(ArrayList<hareket> program, Scanner input) {

        while (true) {
            try {
                System.out.println("\n--- PROGRAM ---");
                System.out.println("-1 - Go Back");
                System.out.println("0 - View Program");

                for (int i = 0; i < program.size(); i++) {
                    System.out.println((i + 1) + " - " + program.get(i).getAd());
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
                            System.out.println((i + 1) + ". " + program.get(i).bilgi());
                        }
                    }
                } else if (secim >= 1 && secim <= program.size()) {
                    hareket secilen = program.get(secim - 1);

                    while (true) {
                        System.out.println("\n--- " + secilen.getAd().toUpperCase() + " ---");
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
                            if (secilen.getAgirlik() == 0) {
                                secilen.setIlkagirlik(yeniagirlik);
                                secilen.setAgirlik(yeniagirlik);
                                System.out.println("Initial weight added: " + yeniagirlik + " kg");
                            } else {
                                System.out.println("Current weight (" + secilen.getAgirlik() + " kg) updated.");
                                secilen.setAgirlik(yeniagirlik);
                            }
                        } else if (islem == 2) {
                            System.out.print("Enter new rep count: ");
                            int yeniTekrar = input.nextInt();
                            if (yeniTekrar <= 0) {
                                throw new IllegalArgumentException("Rep count cannot be 0 or negative!");
                            }
                            if (secilen.getTekrar() == 0) {
                                secilen.setIlktekrar(yeniTekrar);
                                secilen.setTekrar(yeniTekrar);
                                System.out.println("Initial rep count added: " + yeniTekrar);
                            } else {
                                System.out.println("Current rep count (" + secilen.getTekrar() + ") updated.");
                                secilen.setTekrar(yeniTekrar);
                            }
                        } else if (islem == 3) {
                            System.out.print("Enter new set count: ");
                            int yeniSet = input.nextInt();
                            if (yeniSet <= 0) {
                                throw new IllegalArgumentException("Set count cannot be 0 or negative!");
                            }
                            if (secilen.getSet() == 0) {
                                secilen.setIlkset(yeniSet);
                                secilen.setSet(yeniSet);
                                System.out.println("Initial set count added: " + yeniSet);
                            } else {
                                System.out.println("Current set (" + secilen.getSet() + ") updated.");
                                secilen.setSet(yeniSet);
                            }
                        } else if (islem == 4) {
                            System.out.println("\n--- " + secilen.getAd() + " HISTORY (INITIAL VALUES) ---");
                            System.out.println("Initial Weight: " + (secilen.getIlkagirlik() == 0 ? "Not added yet" : secilen.getIlkagirlik() + " kg"));
                            System.out.println("Initial Reps: " + (secilen.getIlktekrar() == 0 ? "Not added yet" : secilen.getIlktekrar()));
                            System.out.println("Initial Sets: " + (secilen.getIlkset() == 0 ? "Not added yet" : secilen.getIlkset()));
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
