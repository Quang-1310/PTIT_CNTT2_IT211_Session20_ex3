package ra.edu.ptit_cntt2_it211_session20_ex3.model.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "user_tokens")
@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class UserToken {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "refresh_token", nullable = false, length = 500)
    private String refreshToken;

    @Column(name = "is_revoked")
    private Boolean isRevoked;

    @Column(name = "is_expired")
    private Boolean isExpired;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private AppUser appUser;
}