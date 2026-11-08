package tech.makridakis.bibitos.domain.model;

import lombok.*;

@Builder
@Getter
@Setter
@AllArgsConstructor
@ToString
public class EmployeeDomain {
    private Long id;
    private String firstName;
    private String lastName;
    private String email;
}
