public class Menu {

    // sadece static metotlar var, nesne olusturulmuyor
    private Menu() {
    }

    private static Kisi_bilgi askUser(){
        if (Profile.getUye().isEmpty()){
            System.out.println("No users yet! Add one in Profiles first.");
            return null;
        }
        int id = wms.readInt("Enter your user ID: ");
        for (Kisi_bilgi k : Profile.getUye()){
            if (k.getId() == id){
                return k;
            }
        }
        System.out.println("User not found!");
        return null;
    }

    public static void main(String[] args){

        while (true){
            System.out.println("=== Workout Management System ===");
            System.out.println("1. Profiles");
            System.out.println("2. Workouts");
            System.out.println("3. Nutrition");
            System.out.println("4. Exit");
            System.out.println("Choose an option:");
            int choice = wms.readInt();

            if (choice == 1){
                wms.input.nextLine(); // kalan satiri temizle
                Profile.main(args);
            }else if (choice == 2){
                Kisi_bilgi user = askUser();
                if (user != null){
                    user.getWorkouts().menu(user.getAd());
                }
            }else if (choice == 3){
                Kisi_bilgi user = askUser();
                if (user != null){
                    Nutrition.menu(user);
                }
            }else if (choice == 4){
                break;
            }else{
                System.out.println("Invalid option!");
            }
        }
    }
}
