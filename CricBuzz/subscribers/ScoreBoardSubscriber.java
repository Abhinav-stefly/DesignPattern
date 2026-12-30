package CricBuzz.subscribers;

import CricBuzz.models.Innning;
import CricBuzz.models.Match;
import CricBuzz.producers.Producer;

public class ScoreBoardSubscriber implements Subscriber {

    private Match match;


    public ScoreBoardSubscriber(Match match) {
        this.match = match;
    }

    @Override
    public void update(Producer producer){
        boolean  isFirstInnings= producer.getMatchData().isFirstInnings();
        Innning innningProducer = isFirstInnings ? producer.getMatchData().getInning1() : producer.getMatchData().getInning2();

        Innning innningSubscriber = isFirstInnings ? match.getInning1() : match.getInning2();

        innningSubscriber.setCurrentBall(innningProducer.getCurrentBall());
        innningSubscriber.setCurrentOver(innningProducer.getCurrentOver());
        innningSubscriber.setWickets(innningProducer.getWickets());
        innningSubscriber.setCurrentScore(innningProducer.getCurrentScore());
    }
}
