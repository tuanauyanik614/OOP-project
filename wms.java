import java.util.ArrayList;
import java.util.Scanner;

public class wms {

    public static final String[] upperBody = {
            "Chest Press", "Bench Press", "Incline Bench Press",
            "Chest Fly", "Lat Pulldown", "Seated Cable Row",
            "Pull-Up", "Dumbbell Row", "Shoulder Press",
            "Lateral Raise", "Front Raise", "Reverse Fly",
            "Biceps Curl", "Hammer Curl", "Triceps Pushdown",
            "Overhead Triceps Extension"};

    public static final String[] lowerBody = {
            "Squat", "Deadlift", "Leg Press",
            "Leg Extension", "Leg Curl", "Romanian Deadlift",
            "Hip Thrust", "Lunges", "Calf Raise",
            "Glute Bridge", "Bulgarian Split Squat", "Hip Abduction"};

    private ArrayList<Workout> workouts;
    private ArrayList<Workout> history;
    public static final Scanner input = new Scanner(System.in);

    public wms() {
        workouts = new ArrayList<>();
        history = new ArrayList<>();
    }

    // harf girilirse tekrar sor
    public static int readInt(){
        while (!input.hasNextInt()){
            input.next();
            System.out.println("Please enter a number!");
        }
        return input.nextInt();
    }

    // overload: once mesaji yazar sonra sayiyi okur
    public static int readInt(String mesaj){
        System.out.println(mesaj);
        return readInt();
    }

    private boolean idExists(int id){
        for (int i = 0; i < workouts.size(); i++){
            if (workouts.get(i).getId() == id){
                return true;
            }
        }
        return false;
    }

    private int findFreeId(){
        int m = 1;
        while (idExists(m)){
            m++;
        }
        return m;
    }

    private Workout findWorkout(int ID){
        for (Workout w : workouts){
            if (w.getId() == ID){
                return w;
            }
        }
        return null;
    }

    private Workout askWorkout(String text){
        if (workouts.isEmpty()){
            System.out.println("No workouts created yet! Please create a workout first.");
            return null;
        }
        Workout w = findWorkout(readInt("Enter the workout ID you want to " + text + ": "));
        if (w == null){
            System.out.println("Invalid ID!");
        }
        return w;
    }

    private void create(){
        Workout w = new Workout(findFreeId());
        w.addExercise();
        workouts.add(w);
        System.out.println("Workout ID:" + w.getId());
    }

    private void showPlan(){
        Workout w = askWorkout("view");
        if (w != null){
            System.out.println("==== Workout " + w.getId() + " ====");
            w.print();
        }
    }

    private void updateWorkout(){
        Workout w = askWorkout("update");
        if (w == null){
            return;
        }
        history.add(w.copy());

        while (true){
            System.out.println("--- Update Workout " + w.getId() + " ---");
            System.out.println("1. Add exercises");
            System.out.println("2. Remove exercises");
            System.out.println("3. Done");
            System.out.println("Choose an option:");
            int choosen = readInt();

            if (choosen == 3){
                break;
            }else if (choosen == 1){
                w.addExercise();
            }else if (choosen == 2){
                w.removeExercise();
            }else{
                System.out.println("Invalid option!");
            }
        }
        System.out.println("Workout " + w.getId() + " updated.");
    }

    private void editWorkout(){
        Workout w = askWorkout("edit");
        if (w == null){
            return;
        }
        history.add(w.copy());
        program.manageProgram(w.getExercises(), input);
    }

    private void deleteWorkout(){
        Workout w = askWorkout("delete");
        if (w != null){
            workouts.remove(w);
            removeHistory(w.getId());
            System.out.println("Workout " + w.getId() + " deleted.");
        }
    }

    private void showHistory(){
        int ID = readInt("Enter the workout ID to see its history: ");

        int version = 0;
        for (int i = 0; i < history.size(); i++){
            if (history.get(i).getId() == ID){
                version++;
                System.out.println("--- Version " + version + " ---");
                history.get(i).print();
            }
        }

        if (version == 0){
            System.out.println("No history for this workout.");
        }
    }

    private void removeHistory(int ID){
        for (int i = history.size() - 1; i >= 0; i--){
            if (history.get(i).getId() == ID){
                history.remove(i);
            }
        }
    }

    // kullanicinin kendi workout menusu
    public void menu(String userName){
        wms app = this;

        while (true){
            System.out.println("=== Workouts of " + userName + " ===");
            System.out.println("1. Create workout");
            System.out.println("2. View workout");
            System.out.println("3. Update workout (add/remove exercises)");
            System.out.println("4. Edit workout (weights/reps/sets)");
            System.out.println("5. Delete workout");
            System.out.println("6. View history");
            System.out.println("7. Back");
            System.out.println("Choose an option:");
            int choice = readInt();

            if (choice == 1){
                app.create();
            }else if (choice == 2){
                app.showPlan();
            }else if (choice == 3){
                app.updateWorkout();
            }else if (choice == 4){
                app.editWorkout();
            }else if (choice == 5){
                app.deleteWorkout();
            }else if (choice == 6){
                app.showHistory();
            }else if (choice == 7){
                break;
            }else{
                System.out.println("Invalid option!");
            }
        }
    }
}
