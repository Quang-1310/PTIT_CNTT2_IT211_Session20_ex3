package ra.edu.ptit_cntt2_it211_session20_ex3.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import ra.edu.ptit_cntt2_it211_session20_ex3.model.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
