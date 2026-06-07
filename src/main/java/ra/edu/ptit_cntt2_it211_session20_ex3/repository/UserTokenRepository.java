package ra.edu.ptit_cntt2_it211_session20_ex3.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ra.edu.ptit_cntt2_it211_session20_ex3.model.entity.UserToken;
import java.util.List;
import java.util.Optional;

public interface UserTokenRepository extends JpaRepository<UserToken, Long> {
    Optional<UserToken> findByRefreshToken(String token);
    List<UserToken> findAllByAppUser_Username(String username);
}
