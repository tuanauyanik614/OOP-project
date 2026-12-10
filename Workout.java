import java.util.ArrayList;

public class Workout {

    private int id;
    ArrayList<hareket> exercises;

    public Workout(int id) {
        this.id = id;
        this.exercises = new ArrayList<>();
    }

    public int getId(){
        return id;
    }

    public void add(String name){
        this.exercises.add(new hareket(name));
    }

    public boolean contains(String name){
        for (hareket h : this.exercises) {
            if (h.ad.equals(name)) {
                return true;
            }
        }
        return false;
    }

    public void upperBody(){
        underMenu(wms.upperBody);
    }

    public void lowerBody(){
        underMenu(wms.lowerBody);
    }

    public void underMenu(String[] list){
        while(true){
            System.out.println("---Exercise Menu---");

            for (int i=0; i < list.length; i++ ){
                System.out.println((i+1) + "." + list[i]);
            }

            int exit = list.length + 1;
            System.out.println(exit + ".exit");
            System.out.println("Choose an exercise or enter " + exit + " to exit:");
            int choosen = wms.readInt();

            if (choosen == exit){
                break;
            }else if (choosen >= 1 && choosen <= (exit - 1)){
                if (!contains(list[(choosen - 1)])){
                    add(list[(choosen - 1)]);
                    System.out.println("Exercise added successfully");
                }else{
                    System.out.println("Exercise already added!");
                }
            }else{
                System.out.println("Invalid Option!");
            }
        }
    }

    public void addExercise(){
        while(true){
            System.out.println("--- Menu ---");
            System.out.println("1. Upper Body");
            System.out.println("2. Lower Body");
            System.out.println("3. Exit");
            System.out.println("Choose an option:");
            int choosen = wms.readInt();

            if (choosen == 3 ){
                break;
            }else if (choosen == 1){
                upperBody();
            }else if (choosen == 2){
                lowerBody();
            }else{
                System.out.println("Invalid option!");
            }
        }
    }

    public ArrayList<hareket> getExercises(){
        return exercises;
    }

    // shows this workout's exercises and lets the user remove them one by one
    public void removeExercise(){
        while(true){
            if (exercises.isEmpty()){
                System.out.println("No exercises left to remove.");
                break;
            }

            System.out.println("---Remove Exercise---");
            for (int i = 0; i < exercises.size(); i++){
                System.out.println((i+1) + "." + exercises.get(i).ad);
            }

            int exit = exercises.size() + 1;
            System.out.println(exit + ".exit");
            System.out.println("Choose an exercise to remove or enter " + exit + " to exit:");
            int choosen = wms.readInt();

            if (choosen == exit){
                break;
            }else if (choosen >= 1 && choosen <= (exit - 1)){
                String name = exercises.get(choosen - 1).ad;
                exercises.remove(choosen - 1);
                System.out.println(name + " removed.");
            }else{
                System.out.println("Invalid Option!");
            }
        }
    }

    // makes a separate copy, so changing this workout later doesn't change the copy
    public Workout copy(){
        Workout c = new Workout(this.id);
        for (hareket h : exercises){
            hareket k = new hareket(h.ad);
            k.agirlik = h.agirlik;
            k.ilkagirlik = h.ilkagirlik;
            k.tekrar = h.tekrar;
            k.ilktekrar = h.ilktekrar;
            k.set = h.set;
            k.ilkset = h.ilkset;
            c.exercises.add(k);
        }
        return c;
    }

    // prints the exercises with their weight / reps / sets
    public void print(){
        if (exercises.isEmpty()){
            System.out.println("(no exercises)");
        }
        for (int i = 0; i < exercises.size(); i++){
            hareket h = exercises.get(i);
            String agirlikYazi = (h.agirlik == 0) ? "-" : (h.agirlik + " kg");
            String tekrarYazi = (h.tekrar == 0) ? "-" : String.valueOf(h.tekrar);
            String setYazi = (h.set == 0) ? "-" : String.valueOf(h.set);
            System.out.println((i + 1) + ". " + h.ad + " | Weight: " + agirlikYazi + " | Reps: " + tekrarYazi + " | Sets: " + setYazi);
        }
    }
}
