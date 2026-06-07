package ra.edu.ptit_cntt2_it211_session20_ex3.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ra.edu.ptit_cntt2_it211_session20_ex3.model.dto.request.RefreshTokenRequest;
import ra.edu.ptit_cntt2_it211_session20_ex3.model.dto.request.UserLogin;
import ra.edu.ptit_cntt2_it211_session20_ex3.model.dto.response.ApiDataResponse;
import ra.edu.ptit_cntt2_it211_session20_ex3.model.dto.response.JWTResponse;
import ra.edu.ptit_cntt2_it211_session20_ex3.service.AuthService;

@RestController
@RequestMapping("/api/inventory/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<ApiDataResponse<JWTResponse>> login(@RequestBody UserLogin userLogin) {
        JWTResponse response = authService.login(userLogin);
        return ResponseEntity.ok(new ApiDataResponse<>(true, "Đăng nhập thành công", response, null, HttpStatus.OK));
    }

    @PostMapping("/refresh")
    public ResponseEntity<ApiDataResponse<JWTResponse>> refresh(@RequestBody RefreshTokenRequest request) {
        JWTResponse response = authService.refresh(request);
        return ResponseEntity.ok(new ApiDataResponse<>(true, "Làm mới Access Token thành công", response, null, HttpStatus.OK));
    }

    @PostMapping("/logout")
    public ResponseEntity<ApiDataResponse<String>> logout() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        authService.logout(username);
        return ResponseEntity.ok(new ApiDataResponse<>(true, "Đăng xuất thành công, toàn bộ session đã đóng", "Đăng xuất thành công", null, HttpStatus.OK));
    }
}
