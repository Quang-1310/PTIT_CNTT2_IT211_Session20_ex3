package ra.edu.ptit_cntt2_it211_session20_ex3.config;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import ra.edu.ptit_cntt2_it211_session20_ex3.model.entity.*;
import ra.edu.ptit_cntt2_it211_session20_ex3.repository.*;

import java.time.LocalDateTime;
import java.util.List;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {
    private final AppUserRepository appUserRepository;
    private final ProductRepository productRepository;
    private final PurchaseOrderRepository purchaseOrderRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        if (appUserRepository.count() > 0) return;

        AppUser user = AppUser.builder()
                .username("quang_hoang")
                .password(passwordEncoder.encode("123456"))
                .email("quang@ptit.edu.vn")
                .build();
        appUserRepository.save(user);

        Product p1 = Product.builder().name("Laptop ASUS ROG").price(30000000.0).build();
        Product p2 = Product.builder().name("Bàn phím cơ AKKO").price(1500000.0).build();
        Product p3 = Product.builder().name("Chuột Logitech G Pro").price(2500000.0).build();
        productRepository.saveAll(List.of(p1, p2, p3));

        PurchaseOrder o1 = PurchaseOrder.builder()
                .orderDate(LocalDateTime.now())
                .status(OrderStatus.COMPLETED)
                .appUser(user)
                .build();
        OrderItem item1 = OrderItem.builder().purchaseOrder(o1).product(p1).quantity(1).unitPrice(30000000.0).build();
        OrderItem item2 = OrderItem.builder().purchaseOrder(o1).product(p2).quantity(2).unitPrice(1500000.0).build();
        o1.setOrderItems(List.of(item1, item2));

        PurchaseOrder o2 = PurchaseOrder.builder()
                .orderDate(LocalDateTime.now())
                .status(OrderStatus.CANCELED)
                .appUser(user)
                .build();
        OrderItem item3 = OrderItem.builder().purchaseOrder(o2).product(p3).quantity(1).unitPrice(2500000.0).build();
        o2.setOrderItems(List.of(item3));

        purchaseOrderRepository.saveAll(List.of(o1, o2));
        System.out.println("=== KHỞI TẠO DỮ LIỆU INVENTORY MẪU THÀNH CÔNG ===");
    }
}
