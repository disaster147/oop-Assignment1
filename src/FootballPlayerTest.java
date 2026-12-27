public class FootballPlayerTest {
    public static void main(String[] args) {
        FootballPlayer p = new FootballPlayer("Arman", "Forward");
        check("normal: goals start at 0", p.getGoals() == 0);
        check("normal: goal is counted", p.scoreGoal() && p.getGoals() == 1);

        Team team = new Team(1);
        check("boundary: empty average is 0", team.averageSalary() == 0);
        check("boundary: empty has no top scorer", team.topScorer() == null);
        check("normal: player is added", team.add(p));
        check("boundary: full team rejects", !team.add(new FootballPlayer("Ali", "Defender")));
        check("invalid: unknown ID not removed", !team.removeById(-5));

        try {
            new FootballPlayer("Ali", "Defender", -1, 1000);
            check("invalid: negative goals", false);
        } catch (IllegalArgumentException e) {
            check("invalid: negative goals", true);
        }
        try {
            p.setSalary(0);
            check("invalid: zero salary", false);
        } catch (IllegalArgumentException e) {
            check("invalid: zero salary", true);
        }
    }

    static void check(String name, boolean ok) {
        System.out.println((ok ? "PASS: " : "FAIL: ") + name);
    }
}
