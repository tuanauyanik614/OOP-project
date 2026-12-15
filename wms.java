import java.util.ArrayList;
import java.util.Scanner;

public class wms {

    static final String[] upperBody = {
            "Chest Press", "Bench Press", "Incline Bench Press",
            "Chest Fly", "Lat Pulldown", "Seated Cable Row",
            "Pull-Up", "Dumbbell Row", "Shoulder Press",
            "Lateral Raise", "Front Raise", "Reverse Fly",
            "Biceps Curl", "Hammer Curl", "Triceps Pushdown",
            "Overhead Triceps Extension"};

    static final String[] lowerBody = {
            "Squat", "Deadlift", "Leg Press",
            "Leg Extension", "Leg Curl", "Romanian Deadlift",
            "Hip Thrust", "Lunges", "Calf Raise",
            "Glute Bridge", "Bulgarian Split Squat", "Hip Abduction"};

    ArrayList<Workout> workouts = new ArrayList<>();
    ArrayList<Workout> history = new ArrayList<>();   // old versions, saved before each change
    static final Scanner input = new Scanner(System.in);

    // reads a number safely: if the user types letters, asks again instead of crashing
    public static int readInt(){
        while (!input.hasNextInt()){
            input.next();   // throw away the wrong input
            System.out.println("Please enter a number!");
        }
        return input.nextInt();
    }

    public boolean idExists(int id){
        for (int i = 0; i < workouts.size(); i++){
            if (workouts.get(i).getId() == id){
                return true;
            }
        }
        return false;
    }

    public int findFreeId(){
        int m = 1;
        while (idExists(m)){
            m++;
        }
        return m;
    }

    public Workout findWorkout(int ID){
        for (Workout w : workouts){
            if (w.getId() == ID){
                return w;
            }
        }
        return null;
    }

    // asks for an ID and returns the workout, or null if it doesn't exist
    public Workout askWorkout(String text){
        if (workouts.isEmpty()){
            System.out.println("No workouts created yet! Please create a workout first.");
            return null;
        }
        System.out.println("Enter the workout ID you want to " + text + ": ");
        Workout w = findWorkout(readInt());
        if (w == null){
            System.out.println("Invalid ID!");
        }
        return w;
    }

    public void create(){
        Workout w = new Workout(findFreeId());
        w.addExercise();
        workouts.add(w);
        System.out.println("Workout ID:" + w.getId());
    }

    public void showPlan(){
        Workout w = askWorkout("view");
        if (w != null){
            System.out.println("==== Workout " + w.getId() + " ====");
            w.print();
        }
    }

    // add or remove exercises
    public void updateWorkout(){
        Workout w = askWorkout("update");
        if (w == null){
            return;
        }
        history.add(w.copy());   // keep the old version before changing anything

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

    // change weight / reps / sets of one workout
    public void editWorkout(){
        Workout w = askWorkout("edit");
        if (w == null){
            return;
        }
        history.add(w.copy());   // keep the old version before changing anything
        program.manageProgram(w.getExercises(), input);
    }

    public void deleteWorkout(){
        Workout w = askWorkout("delete");
        if (w != null){
            workouts.remove(w);
            removeHistory(w.getId());   // the ID can be reused, so its old history must go too
            System.out.println("Workout " + w.getId() + " deleted.");
        }
    }

    public void showHistory(){
        System.out.println("Enter the workout ID to see its history: ");
        int ID = readInt();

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

    public void removeHistory(int ID){
        for (int i = history.size() - 1; i >= 0; i--){
            if (history.get(i).getId() == ID){
                history.remove(i);
            }
        }
    }

    // the workout menu of ONE user (each user has their own wms object)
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

    public static void main(String[] args){

        while (true){
            System.out.println("=== Workout Management System ===");
            System.out.println("1. Profiles");
            System.out.println("2. Choose user (workouts)");
            System.out.println("3. Exit");
            System.out.println("Choose an option:");
            int choice = readInt();

            if (choice == 1){
                input.nextLine();   // Profile reads whole lines, so clear the rest of this line first
                Profile.main(args);
            }else if (choice == 2){
                if (Profile.Uye.isEmpty()){
                    System.out.println("No users yet! Add one in Profiles first.");
                }else{
                    System.out.println("Enter your user ID: ");
                    int id = readInt();
                    Kisi_bilgi user = null;
                    for (Kisi_bilgi k : Profile.Uye){
                        if (k.getId() == id){
                            user = k;
                        }
                    }
                    if (user == null){
                        System.out.println("User not found!");
                    }else{
                        user.getWorkouts().menu(user.getAd());   // only this user's workouts
                    }
                }
            }else if (choice == 3){
                break;
            }else{
                System.out.println("Invalid option!");
            }
        }
    }
}
