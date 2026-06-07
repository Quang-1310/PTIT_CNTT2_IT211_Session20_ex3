package ra.edu.ptit_cntt2_it211_session20_ex3.model.dto.response;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class JWTResponse {
    private String accessToken;
    private String refreshToken;
    private String username;
}
