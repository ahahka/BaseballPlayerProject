public class BaseballPlayer {
    private String name;
    private String team;
    private double battingAverage;

    public BaseballPlayer(String name, String team, double battingAverage) {
        this.name = name;
        this.team = team;
        this.battingAverage = battingAverage;
    }

    public String getName() {
        return name;
    }

    public String getTeam() {
        return team;
    }

    public double getBattingAverage() {
        return battingAverage;
    }

    // Mutator (setter) methods
    public void setName(String name) {
        this.name = name;
    }

    public void setTeam(String team) {
        this.team = team;
    }

    public void setBattingAverage(double battingAverage) {
        this.battingAverage = battingAverage;
    }

    @Override
    public String toString() {
        return name + " (" + team + "), " + battingAverage;
    }
}
