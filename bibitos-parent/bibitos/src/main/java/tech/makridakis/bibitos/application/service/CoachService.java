package tech.makridakis.bibitos.application.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tech.makridakis.bibitos.application.port.primary.CoachPort;
import tech.makridakis.bibitos.domain.model.Coach;

@Service
@RequiredArgsConstructor
public class CoachService implements CoachPort {

    private final Coach cricketCoach;

    @Override
    public String getDailyWorkout() {
        return cricketCoach.getDailyWorkout();
    }
}
