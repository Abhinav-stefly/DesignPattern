package CricBuzz.producers;

import CricBuzz.models.Match;
import CricBuzz.subscribers.Subscriber;

import java.util.ArrayList;
import java.util.List;

public class ICCScoreProducer implements Producer {

     Match match;
    private List<Subscriber> subscribers;


    public ICCScoreProducer(Match match) {
        this.match = match;
        this.subscribers = new ArrayList<>();
    }
 public void scoreboardUpdated(String runs, String over, String ball,String wickets, boolean isFirstInnings){
        /// get api call to fetch data....
        this.notifySubscribers();
 }
    @Override
    public Match getMatchData() {
        return this.match;
    }

    @Override
    public void subscribe(Subscriber subscriber) {
this.subscribers.add(subscriber);
    }

    @Override
    public void unsubscribe(Subscriber subscriber) {
 this.subscribers.remove(subscriber);
    }

    @Override
    public void notifySubscribers() {
for(Subscriber subscriber : this.subscribers){
    subscriber.update(this);
}
    }
}
