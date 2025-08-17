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


    public ArrayList<BaseballPlayer> getAllPlayersOnTeam(String team) {
        ArrayList<BaseballPlayer> playersOnTeam = new ArrayList<>();

        for (BaseballPlayer b:players) {
            if(b.getTeam().equals(team)) {
                playersOnTeam.add(b);
            }
        }
        return playersOnTeam;
    }

    public BaseballPlayer getHighestAvg(String team) {
        BaseballPlayer max = getAllPlayersOnTeam(team).get(0);
        for (BaseballPlayer b: getAllPlayersOnTeam(team)) {
            if (b.getBattingAverage() > max.getBattingAverage()){
                max = b;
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