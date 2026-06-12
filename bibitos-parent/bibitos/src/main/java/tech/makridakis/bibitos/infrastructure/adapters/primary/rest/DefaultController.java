package tech.makridakis.bibitos.infrastructure.adapters.primary.rest;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tech.makridakis.bibitos.application.port.primary.CoachPort;


@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class DefaultController {

    private final CoachPort coachPort;

    @GetMapping("hello")
    public ResponseEntity<String> helloWorld() {
        return ResponseEntity.ok("Hello World");
    }

    @GetMapping("workout")
    public ResponseEntity<String> workout() {
        return ResponseEntity.ok(coachPort.getDailyWorkout());
    }
}
