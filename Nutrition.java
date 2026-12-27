import java.util.ArrayList;

public class Nutrition {

    // nested class: gunluk toplam degerleri tutar
    private static class Totals {
        private double cal;
        private double protein;
        private double carbs;
        private double fat;

        public Totals() {
            cal = 0;
            protein = 0;
            carbs = 0;
            fat = 0;
        }

        public void add(Food f) {
            cal += f.getKalori();
            protein += f.getProtein();
            carbs += f.getKarbonhidrat();
            fat += f.getYag();
        }
    }

    // sadece static metotlar var, nesne olusturulmuyor
    private Nutrition() {
    }

    // 100 gr icin degerler
    private static final Food[] foods = {
            new Food("Chicken Breast (cooked)", 165, 31, 0, 3.6),
            new Food("Beef, ground (cooked)", 250, 26, 0, 15),
            new Food("Salmon", 208, 20, 0, 13),
            new Food("Egg", 155, 13, 1.1, 11),
            new Food("Rice (cooked)", 130, 2.7, 28, 0.3),
            new Food("Pasta (cooked)", 131, 5, 25, 1.1),
            new Food("Potato (boiled)", 87, 1.9, 20, 0.1),
            new Food("Oats", 389, 16.9, 66, 6.9),
            new Food("White Bread", 265, 9, 49, 3.2),
            new Food("Milk (whole)", 61, 3.2, 4.8, 3.3),
            new Food("Yogurt (full-fat)", 61, 3.5, 4.7, 3.3),
            new Food("Feta Cheese", 264, 14, 4, 21),
            new Food("Banana", 89, 1.1, 23, 0.3),
            new Food("Apple", 52, 0.3, 14, 0.2),
            new Food("Peanut Butter", 588, 25, 20, 50),
            new Food("Olive Oil", 884, 0, 0, 100)};

    private static double readPositiveDouble(){
        while (true){
            String s = wms.input.next().replace(",", ".");
            try {
                double d = Double.parseDouble(s);
                if (d > 0){
                    return d;
                }
                System.out.println("Must be bigger than 0! Try again:");
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number!");
            }
        }
    }

    private static double round(double d){
        return Math.round(d * 10) / 10.0;
    }

    // kullanicidan cinsiyet, aktivite ve hedefi sorar
    public static void calculateNeeds(Kisi_bilgi user){
        System.out.println("Gender: 1. Male  2. Female");
        int gender = wms.readInt();
        while (gender != 1 && gender != 2){
            System.out.println("Please enter 1 or 2:");
            gender = wms.readInt();
        }

        System.out.println("Activity level:");
        System.out.println("1. Little or no exercise");
        System.out.println("2. Light (1-3 days a week)");
        System.out.println("3. Moderate (3-5 days a week)");
        System.out.println("4. Hard (6-7 days a week)");
        int activity = wms.readInt();
        while (activity < 1 || activity > 4){
            System.out.println("Please enter 1-4:");
            activity = wms.readInt();
        }

        System.out.println("Goal: 1. Lose weight  2. Keep weight  3. Gain weight");
        int goal = wms.readInt();
        while (goal < 1 || goal > 3){
            System.out.println("Please enter 1-3:");
            goal = wms.readInt();
        }

        calculateNeeds(user, gender, activity, goal);
    }

    // overload: degerler hazirsa direkt hesaplar (Mifflin-St Jeor formulu)
    public static void calculateNeeds(Kisi_bilgi user, int gender, int activity, int goal){
        double kg = user.getKilo();
        double cm = user.getBoy();
        if (cm < 3){
            cm = cm * 100; // metre girildiyse cm yap
        }
        int age = user.getYas();

        double bmr = 10 * kg + 6.25 * cm - 5 * age;
        if (gender == 1){
            bmr = bmr + 5;
        }else{
            bmr = bmr - 161;
        }

        double calories;
        if (activity == 1){
            calories = bmr * 1.2;
        }else if (activity == 2){
            calories = bmr * 1.375;
        }else if (activity == 3){
            calories = bmr * 1.55;
        }else{
            calories = bmr * 1.725;
        }

        if (goal == 1){
            calories = calories - 500;
        }else if (goal == 3){
            calories = calories + 300;
        }

        // protein 2 gr/kg, yag %25, kalan karbonhidrat
        double protein = 2 * kg;
        double fat = calories * 0.25 / 9;
        double carbs = (calories - protein * 4 - fat * 9) / 4;
        if (carbs < 0){
            carbs = 0;
        }

        user.setNutritionGoal(new NutritionGoal(round(calories), round(protein), round(carbs), round(fat)));

        System.out.println("--- Your daily needs ---");
        System.out.println("Calories: " + round(calories) + " kcal");
        System.out.println("Protein:  " + round(protein) + " g");
        System.out.println("Carbs:    " + round(carbs) + " g");
        System.out.println("Fat:      " + round(fat) + " g");
    }

    public static void addFood(Kisi_bilgi user){
        System.out.println("--- Food List (values for 100 g) ---");
        for (int i = 0; i < foods.length; i++){
            System.out.println((i + 1) + ". " + foods[i].getAd() + "  [" + foods[i].getKalori() + " kcal]");
        }
        int back = foods.length + 1;
        System.out.println(back + ". Back");
        System.out.println("Choose a food:");
        int choice = wms.readInt();

        if (choice == back){
            return;
        }
        if (choice < 1 || choice > back){
            System.out.println("Invalid option!");
            return;
        }

        Food f = foods[choice - 1];
        System.out.println("How many grams?");
        double gram = readPositiveDouble();
        addFood(user, f, gram);
    }

    // overload: yemek ve gram belliyse direkt ekler
    public static void addFood(Kisi_bilgi user, Food f, double gram){
        double rate = gram / 100;

        Food eaten = new Food(f.getAd() + " (" + round(gram) + " g)",
                round(f.getKalori() * rate), round(f.getProtein() * rate),
                round(f.getKarbonhidrat() * rate), round(f.getYag() * rate));
        user.getEatenToday().add(eaten);
        System.out.println("Added: " + eaten);
    }

    public static void showToday(Kisi_bilgi user){
        ArrayList<Food> list = user.getEatenToday();
        System.out.println("--- Today ---");
        if (list.isEmpty()){
            System.out.println("Nothing eaten yet.");
        }

        Totals t = new Totals();
        for (int i = 0; i < list.size(); i++){
            Food f = list.get(i);
            System.out.println((i + 1) + ". " + f.bilgi());
            t.add(f);
        }
        double cal = t.cal;
        double protein = t.protein;
        double carbs = t.carbs;
        double fat = t.fat;

        NutritionGoal g = user.getNutritionGoal();
        if (g == null){
            System.out.println("Total: " + round(cal) + " kcal | Protein " + round(protein) + " g | Carbs " + round(carbs) + " g | Fat " + round(fat) + " g");
            System.out.println("(Calculate your daily needs to compare with your goal.)");
        }else{
            System.out.println("Calories: " + round(cal) + " / " + g.getHedefKalori() + " kcal  (left: " + round(g.getHedefKalori() - cal) + ")");
            System.out.println("Protein:  " + round(protein) + " / " + g.getHedefProtein() + " g  (left: " + round(g.getHedefProtein() - protein) + ")");
            System.out.println("Carbs:    " + round(carbs) + " / " + g.getHedefKarbonhidrat() + " g  (left: " + round(g.getHedefKarbonhidrat() - carbs) + ")");
            System.out.println("Fat:      " + round(fat) + " / " + g.getHedefYag() + " g  (left: " + round(g.getHedefYag() - fat) + ")");
        }
    }

    public static void menu(Kisi_bilgi user){
        while (true){
            System.out.println("=== Nutrition of " + user.getAd() + " ===");
            System.out.println("1. Calculate daily needs");
            System.out.println("2. Add food");
            System.out.println("3. Today's summary");
            System.out.println("4. Start a new day");
            System.out.println("5. Back");
            System.out.println("Choose an option:");
            int choice = wms.readInt();

            if (choice == 1){
                calculateNeeds(user);
            }else if (choice == 2){
                addFood(user);
            }else if (choice == 3){
                showToday(user);
            }else if (choice == 4){
                user.getEatenToday().clear();
                System.out.println("New day started. Today's list is empty.");
            }else if (choice == 5){
                break;
            }else{
                System.out.println("Invalid option!");
            }
        }
    }
}
