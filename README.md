# Workout Management System

A console app in Java, made for our OOP course. Each user has their own profile, their own workouts and their own daily nutrition. All data is kept in memory while the program runs (no database or files).

## How to run

```
javac *.java
java Menu
```

## Main menu

```
1. Profiles
2. Workouts
3. Nutrition
4. Exit
```

Workouts and Nutrition ask for a user ID first, so every user only sees their own data.

## Features

### Profiles
- Add a user: name, surname, phone, age, weight, height
- IDs start at 1 and reuse the lowest free number
- Delete a user (deleted users go to the old members list)
- Show and update a user's info
- Input checks: letters only for names, 11 digits for phone

### Workouts
- Create workouts from 16 upper body and 12 lower body exercises
- A user can have more than one workout, each with its own ID (lowest free number)
- Add or remove exercises, delete a workout
- Set weight, reps and sets for each exercise
- Workout history: old versions are saved before each change

### Nutrition
- Calculate daily calories and macros (Mifflin-St Jeor formula, using age, weight, height, gender, activity level and goal)
- Add food by grams from a list of 16 foods
- Today's summary: totals compared with the daily goal
- Start a new day

## Files

| File | Part |
|---|---|
| `Menu.java` | Main menu (start here) |
| `Profile.java` | Profiles menu |
| `Kisi_bilgi.java` | One user and their data |
| `wms.java` | Workout menu |
| `Workout.java` | One workout |
| `program.java` | Weight / reps / sets settings |
| `Item.java` | Abstract parent class of `hareket` and `Food` |
| `hareket.java` | One exercise |
| `Nutrition.java` | Nutrition menu and calculations |
| `Food.java` | One food |
| `NutritionGoal.java` | Daily calorie and macro goal |
