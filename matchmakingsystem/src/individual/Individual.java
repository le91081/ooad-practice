package individual;

public class Individual {
    private static int USER_ID = 0;
    private final Gender gender;
    private final Coord coord;
    private final int id;
    private int age;
    private String intro;
    private String habits;


    public Individual(Gender gender, int age, String intro, String habits, Coord coord) {
        this.id = ++USER_ID;
        this.gender = gender;
        this.coord = coord;
        setAge(age);
        setIntro(intro);
        setHabits(habits);
    }

    private void setAge(int age) {
        if (age < 18) {
            throw new IllegalArgumentException("Age must be at least 18.");
        }
        this.age = age;
    }

    private void setIntro(String intro) {
        if (intro != null && intro.trim().length() > 200) {
            throw new IllegalArgumentException("Intro must be less than 200 characters.");
        }
        this.intro = intro;
    }

    public Coord getCoord() {
        return coord;
    }

    public String getHabits() {
        return habits;
    }

    private void setHabits(String habits) {
        if (habits != null) {
            String[] habitArray = habits.split(",");
            for (String habit : habitArray) {
                if (habit.trim().isEmpty() || habit.trim().length() > 10) {
                    throw new IllegalArgumentException("Each habit must be between 1 and 10 characters.");
                }
            }
        }
        this.habits = habits;
    }

    @Override
    public String toString() {
        return "Individual{" +
                "id=" + id +
                ", gender=" + gender +
                ", coord=" + coord +
                ", age=" + age +
                ", intro='" + intro + '\'' +
                ", habits='" + habits + '\'' +
                '}';
    }

}
