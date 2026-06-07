package ra.edu.ptit_cntt2_it211_session20_ex3.model.dto.request;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RefreshTokenRequest {
    private String refreshToken;
}
