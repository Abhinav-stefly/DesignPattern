package CricBuzz.models;

import java.util.ArrayList;
import java.util.List;

public class Match {
    private String matchhId;
    private String team1;
    private String team2;
    private String venue;
    private String time;
    private String status;
    private Innning inning1;
    private Innning inning2;
    private List<String> commentary;
  private boolean isFirstInnings;
    public Match(String matchhId, String team1, String team2, String venue, String time, String status, Innning inning1, Innning inning2) {
        this.matchhId = matchhId;
        this.team1 = team1;
        this.team2 = team2;
        this.venue = venue;
        this.time = time;
        this.status = status;
        this.inning1 = inning1;
        this.inning2 = inning2;
        this.commentary =new ArrayList<>();
        this.isFirstInnings=true;
    }

    public boolean isFirstInnings() {
        return isFirstInnings;
    }

    public void setFirstInnings(boolean firstInnings) {
        isFirstInnings = firstInnings;
    }

    public List<String> getCommentary() {
        return commentary;
    }

    public void setCommentary(List<String> commentary) {
        this.commentary = commentary;
    }

    public Innning getInning1() {
        return inning1;
    }

    public Innning getInning2() {
        return inning2;
    }

    public String getMatchhId() {
        return matchhId;
    }

    public String getStatus() {
        return status;
    }

    public String getTeam1() {
        return team1;
    }

    public String getTeam2() {
        return team2;
    }

    public String getTime() {
        return time;
    }

    public String getVenue() {
        return venue;
    }

    public void setMatchhId(String matchhId) {
        this.matchhId = matchhId;
    }

    public void setTeam2(String team2) {
        this.team2 = team2;
    }

    public void setInning1(Innning inning1) {
        this.inning1 = inning1;
    }

    public void setInning2(Innning inning2) {
        this.inning2 = inning2;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setTeam1(String team1) {
        this.team1 = team1;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public void setVenue(String venue) {
        this.venue = venue;
    }
}
