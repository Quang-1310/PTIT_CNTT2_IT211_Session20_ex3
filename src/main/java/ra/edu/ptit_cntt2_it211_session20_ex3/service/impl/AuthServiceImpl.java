package ra.edu.ptit_cntt2_it211_session20_ex3.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import ra.edu.ptit_cntt2_it211_session20_ex3.model.dto.request.RefreshTokenRequest;
import ra.edu.ptit_cntt2_it211_session20_ex3.model.dto.request.UserLogin;
import ra.edu.ptit_cntt2_it211_session20_ex3.model.dto.response.JWTResponse;
import ra.edu.ptit_cntt2_it211_session20_ex3.model.entity.AppUser;
import ra.edu.ptit_cntt2_it211_session20_ex3.model.entity.UserToken;
import ra.edu.ptit_cntt2_it211_session20_ex3.repository.AppUserRepository;
import ra.edu.ptit_cntt2_it211_session20_ex3.repository.UserTokenRepository;
import ra.edu.ptit_cntt2_it211_session20_ex3.security.jwt.JWTProvider;
import ra.edu.ptit_cntt2_it211_session20_ex3.security.principal.CustomUserDetails;
import ra.edu.ptit_cntt2_it211_session20_ex3.service.AuthService;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {
    private final AuthenticationManager authenticationManager;
    private final JWTProvider jwtProvider;
    private final AppUserRepository appUserRepository;
    private final UserTokenRepository userTokenRepository;

    public JWTResponse login(UserLogin userLogin) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(userLogin.getUsername(), userLogin.getPassword())
        );
        CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
        String accessToken = jwtProvider.generateToken(userDetails);

        AppUser appUser = appUserRepository.findByUsername(userDetails.getUsername()).orElseThrow();
        UserToken userToken = UserToken.builder()
                .refreshToken(UUID.randomUUID().toString())
                .isRevoked(false)
                .isExpired(false)
                .appUser(appUser)
                .build();
        userTokenRepository.save(userToken);

        return JWTResponse.builder()
                .accessToken(accessToken)
                .refreshToken(userToken.getRefreshToken())
                .username(appUser.getUsername())
                .build();
    }

    @Override
    public JWTResponse refresh(RefreshTokenRequest request) {
        UserToken tokenDb = userTokenRepository.findByRefreshToken(request.getRefreshToken())
                .filter(t -> !t.getIsRevoked() && !t.getIsExpired())
                .orElseThrow(() -> new RuntimeException("Refresh Token đã hết hạn hoặc bị thu hồi"));

        CustomUserDetails userDetails = CustomUserDetails.builder()
                .id(tokenDb.getAppUser().getId())
                .username(tokenDb.getAppUser().getUsername())
                .build();

        String newAccessToken = jwtProvider.generateToken(userDetails);
        return JWTResponse.builder()
                .accessToken(newAccessToken)
                .refreshToken(tokenDb.getRefreshToken())
                .username(tokenDb.getAppUser().getUsername())
                .build();
    }

    public void logout(String username) {
        List<UserToken> activeTokens = userTokenRepository.findAllByAppUser_Username(username);
        activeTokens.stream().forEach(t -> t.setIsRevoked(true));
        userTokenRepository.saveAll(activeTokens);
    }
}
