public class FootballPlayer {
    private static int nextId = 1;

    private final int id;
    private final String name;
    private String position;
    private int goals;
    private double salary;
    private boolean injured;

    public FootballPlayer(String name, String position, int goals, double salary) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name must not be empty");
        }
        if (goals < 0) {
            throw new IllegalArgumentException("Goals cannot be negative");
        }
        this.name = name;
        setPosition(position);
        this.goals = goals;
        setSalary(salary);
        this.id = nextId++; // only a valid player gets an ID
    }

    public FootballPlayer(String name, String position) {
        this(name, position, 0, 1000.0);
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getPosition() { return position; }
    public int getGoals() { return goals; }
    public double getSalary() { return salary; }
    public boolean isInjured() { return injured; }

    public void setPosition(String position) {
        if (position == null || position.isBlank()) {
            throw new IllegalArgumentException("Position must not be empty");
        }
        this.position = position;
    }

    public void setSalary(double salary) {
        if (!Double.isFinite(salary) || salary <= 0) {
            throw new IllegalArgumentException("Salary must be positive");
        }
        this.salary = salary;
    }

    public boolean scoreGoal() {
        if (injured) {
            return false;
        }
        goals++;
        return true;
    }

    public void injure() { injured = true; }

    public void recover() { injured = false; }

    public void raiseSalary(double percent) {
        if (percent <= 0) {
            throw new IllegalArgumentException("Percent must be positive");
        }
        setSalary(salary * (1 + percent / 100));
    }

    @Override
    public String toString() {
        return "#" + id + " " + name + " (" + position + "), goals: " + goals
                + ", salary: " + salary + (injured ? ", injured" : ", fit");
    }
}