package tech.makridakis.bibitos.domain.model;

import org.springframework.stereotype.Component;

@Component
public class CricketCoachDomain implements Coach {

    @Override
    public String getDailyWorkout() {
        return "Laufe 5 Kilometer und mache 100 Liegestütze";
    }
}
