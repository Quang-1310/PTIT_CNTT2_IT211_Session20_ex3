package ra.edu.ptit_cntt2_it211_session20_ex3.model.dto.response;

import lombok.*;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderSummaryDTO {
    private Double totalSpent;
    private List<String> purchasedItems;
}
