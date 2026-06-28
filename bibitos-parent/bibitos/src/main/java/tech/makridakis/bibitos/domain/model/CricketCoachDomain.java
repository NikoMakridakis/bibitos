package tech.makridakis.bibitos.domain.model;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Component;

@Getter
@Setter
@Builder
@Component
public class CricketCoachDomain implements Coach {

    public String getDailyWorkout() {
        return "Laufe 5 Kilometer und mache 100 Liegestütze";
    }
}
