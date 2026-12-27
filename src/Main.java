public class Main {
    public static void main(String[] args) {
        Team team = new Team(2);
        System.out.println("Empty team:");
        team.printAll();

        FootballPlayer a = new FootballPlayer("Arman", "Forward", 5, 2000);
        FootballPlayer b = new FootballPlayer("Dias", "Defender");
        System.out.println("Add first: " + team.add(a));
        System.out.println("Add second: " + team.add(b));
        System.out.println("Add to full team: " + team.add(new FootballPlayer("Alibek", "Goalkeeper")));

        System.out.println("Goal scored: " + a.scoreGoal());
        b.injure();
        System.out.println("Injured player scores: " + b.scoreGoal());
        System.out.println("Fit players: " + team.fitPlayers().length);
        b.recover();
        a.raiseSalary(10);
        b.setPosition("Midfielder");
        b.setSalary(1500);

        System.out.println("Details: " + a.getId() + ", " + a.getName() + ", " + a.getPosition()
                + ", " + a.getGoals() + ", " + a.getSalary() + ", injured: " + a.isInjured());
        System.out.println("All players:");
        team.printAll();
        System.out.println("Find by ID: " + team.findById(a.getId()));
        System.out.println("Average salary: " + team.averageSalary());
        System.out.println("Top scorer: " + team.topScorer());
        System.out.println("Removed: " + team.removeById(a.getId()));
        System.out.println("Players left: " + team.getSize());

        try {
            new FootballPlayer("Bad", "Forward", -1, 1000);
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected: " + e.getMessage());
        }
    }
}