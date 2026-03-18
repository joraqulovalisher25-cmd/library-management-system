package uz.pdp.model.dto.auth;




import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Builder
public class AuthorDto {
    private String id;
    private String fullName;
}