package ra.edu.ptit_cntt2_it211_session20_ex3.service;

import ra.edu.ptit_cntt2_it211_session20_ex3.model.dto.request.RefreshTokenRequest;
import ra.edu.ptit_cntt2_it211_session20_ex3.model.dto.request.UserLogin;
import ra.edu.ptit_cntt2_it211_session20_ex3.model.dto.response.JWTResponse;

public interface AuthService {
    JWTResponse login(UserLogin userLogin);
    JWTResponse refresh(RefreshTokenRequest request);
    void logout(String username);
}
