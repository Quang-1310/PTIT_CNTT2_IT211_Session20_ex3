package ra.edu.ptit_cntt2_it211_session20_ex3.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ra.edu.ptit_cntt2_it211_session20_ex3.model.entity.PurchaseOrder;
import java.util.List;

public interface PurchaseOrderRepository extends JpaRepository<PurchaseOrder, Long> {
    List<PurchaseOrder> findAllByAppUser_Id(Long userId);
}
