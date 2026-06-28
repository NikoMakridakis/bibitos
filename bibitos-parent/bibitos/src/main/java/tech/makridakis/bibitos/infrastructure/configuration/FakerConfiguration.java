package tech.makridakis.bibitos.infrastructure.configuration;

import net.datafaker.Faker;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Locale;

@Configuration
public class FakerConfiguration {

    @Bean
    Faker faker() {
        return new Faker(Locale.of("DE"));
    }
}
