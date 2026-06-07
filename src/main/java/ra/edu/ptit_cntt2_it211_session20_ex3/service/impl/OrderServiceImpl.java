package ra.edu.ptit_cntt2_it211_session20_ex3.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import ra.edu.ptit_cntt2_it211_session20_ex3.model.dto.response.OrderSummaryDTO;
import ra.edu.ptit_cntt2_it211_session20_ex3.model.entity.OrderStatus;
import ra.edu.ptit_cntt2_it211_session20_ex3.model.entity.PurchaseOrder;
import ra.edu.ptit_cntt2_it211_session20_ex3.repository.PurchaseOrderRepository;
import ra.edu.ptit_cntt2_it211_session20_ex3.security.principal.CustomUserDetails;
import ra.edu.ptit_cntt2_it211_session20_ex3.service.OrderService;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {
    private final PurchaseOrderRepository purchaseOrderRepository;

    @Override
    public OrderSummaryDTO getMySummary() {
        CustomUserDetails currentUser = (CustomUserDetails) SecurityContextHolder.getContext()
                .getAuthentication().getPrincipal();
        Long userId = currentUser.getId();

        List<PurchaseOrder> rawOrders = purchaseOrderRepository.findAllByAppUser_Id(userId);

        Double totalSpent = rawOrders.stream()
                .filter(order -> order.getStatus() == OrderStatus.COMPLETED)
                .flatMap(order -> order.getOrderItems().stream())
                .mapToDouble(item -> item.getQuantity() * item.getUnitPrice())
                .sum();

        List<String> purchasedItems = rawOrders.stream()
                .filter(order -> order.getStatus() == OrderStatus.COMPLETED)
                .flatMap(order -> order.getOrderItems().stream())
                .map(item -> item.getProduct().getName())
                .distinct()
                .toList();

        return OrderSummaryDTO.builder()
                .totalSpent(totalSpent)
                .purchasedItems(purchasedItems)
                .build();
    }
}
