package tech.makridakis.bibitos.infrastructure.adapters.primary.rest.exception;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Builder
@Getter
@Setter
public class ApiErrorDTO {
    private Integer statusCode;
    private String message;
}
