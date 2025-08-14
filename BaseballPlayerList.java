import java.util.ArrayList;
import java.util.List;

public class BaseballPlayerList {
    private List<BaseballPlayer> players;

    public BaseballPlayerList(List<BaseballPlayer> players){
        this.players = players;
    }

    public BaseballPlayerList() {
        players = new ArrayList<>();
    }

    public void add(String name, String team, double avg) {
        players.add(new BaseballPlayer(name, team, avg));
    }

    public BaseballPlayer getHighestAvg(String team) {
        BaseballPlayer max = new BaseballPlayer("None", "None", 0);
        for (int i = 0; i < players.size(); i++) {
            if (players.get(i).getTeam().equals(team) && players.get(i).getBattingAverage() > max.getBattingAverage()) {
                max = players.get(i);
            }
        }
        return max;
    }
}
/*
 * Milestone Three - Reflect and Answer How can we use abstraction and 
 * modularity design principles to solve this in the best way possible?
 * 
 * We can use abstraction and modularity design principles to solve this in the best way possible by utilizing good, foundational organization for code to be efficiently reused across classes to solve the main issue.
 * 
 * How does encapsulation play a role, what are we “hiding” from other potential clients?
 * 
 * Encapsulation allows us to ignore code that we are already sure works. Our client does not need to see this code that is tried and true.
 */