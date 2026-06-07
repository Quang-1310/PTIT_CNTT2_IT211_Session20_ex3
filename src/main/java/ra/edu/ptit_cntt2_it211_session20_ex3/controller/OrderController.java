package ra.edu.ptit_cntt2_it211_session20_ex3.controller;


import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ra.edu.ptit_cntt2_it211_session20_ex3.model.dto.response.ApiDataResponse;
import ra.edu.ptit_cntt2_it211_session20_ex3.model.dto.response.OrderSummaryDTO;
import ra.edu.ptit_cntt2_it211_session20_ex3.service.OrderService;

@RestController
@RequestMapping("/api/inventory/orders")
@RequiredArgsConstructor
public class OrderController {
    private final OrderService orderService;

    @GetMapping("/my-summary")
    public ResponseEntity<ApiDataResponse<OrderSummaryDTO>> getMySummary() {
        OrderSummaryDTO summary = orderService.getMySummary();
        return ResponseEntity.ok(new ApiDataResponse<>(true, "Thống kê lịch sử mua hàng thành công", summary, null, HttpStatus.OK));
    }
}
