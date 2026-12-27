import java.util.Arrays;

public class Team {
    private final FootballPlayer[] players;
    private int size;

    public Team(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive");
        }
        players = new FootballPlayer[capacity];
    }

    public int getSize() { return size; }

    public boolean add(FootballPlayer player) {
        if (player == null) {
            throw new IllegalArgumentException("Player must not be null");
        }
        if (size == players.length || findById(player.getId()) != null) {
            return false;
        }
        players[size++] = player;
        return true;
    }

    public boolean removeById(int id) {
        for (int i = 0; i < size; i++) {
            if (players[i].getId() == id) {
                for (int j = i; j < size - 1; j++) {
                    players[j] = players[j + 1];
                }
                players[--size] = null;
                return true;
            }
        }
        return false;
    }

    public FootballPlayer findById(int id) {
        for (int i = 0; i < size; i++) {
            if (players[i].getId() == id) {
                return players[i];
            }
        }
        return null;
    }

    public double averageSalary() {
        if (size == 0) {
            return 0;
        }
        double sum = 0;
        for (int i = 0; i < size; i++) {
            sum += players[i].getSalary();
        }
        return sum / size;
    }

    public FootballPlayer topScorer() {
        if (size == 0) {
            return null;
        }
        FootballPlayer best = players[0];
        for (int i = 1; i < size; i++) {
            if (players[i].getGoals() > best.getGoals()) {
                best = players[i];
            }
        }
        return best;
    }

    public FootballPlayer[] fitPlayers() {
        FootballPlayer[] result = new FootballPlayer[size];
        int count = 0;
        for (int i = 0; i < size; i++) {
            if (!players[i].isInjured()) {
                result[count++] = players[i];
            }
        }
        return Arrays.copyOf(result, count);
    }

    public void printAll() {
        if (size == 0) {
            System.out.println("The team is empty");
        }
        for (int i = 0; i < size; i++) {
            System.out.println(players[i]);
        }
    }
}
