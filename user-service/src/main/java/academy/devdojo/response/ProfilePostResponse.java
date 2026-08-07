package academy.devdojo.response;

import lombok.*;

@Setter
@Getter
@Builder
@AllArgsConstructor
@NoArgsConstructor//contrutor vazio para o JPA
public class ProfilePostResponse {
    private Long id;
}
