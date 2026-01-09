package org.example.google_shop.controller;


import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.example.google_shop.dto.request.OrderCreateRequest;
import org.example.google_shop.dto.request.OrderFilterRequest;
import org.example.google_shop.dto.response.SuccessResponse;
import org.example.google_shop.entity.order.Status;
import org.example.google_shop.entity.user.User;
import org.example.google_shop.service.OrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
@Tag(name =   "Order")
public class OrderController {
    private final OrderService orderService ;

    @PostMapping("/create")
    public ResponseEntity<?> createOrder(@RequestBody OrderCreateRequest orderRequest,
                                         @AuthenticationPrincipal User user){
        orderService.createOrder(orderRequest, user);
        return ResponseEntity.ok("Order created successfully");
    }



    @PostMapping("/create-many")
    public ResponseEntity<?> createManyOrder(@RequestBody List<OrderCreateRequest> orderRequest,
                                         @AuthenticationPrincipal User user){
        orderService.createManyOrder(orderRequest, user);
        return ResponseEntity.ok("Order created successfully");
    }


    @DeleteMapping("/cancel")
    public ResponseEntity<?> cancelOrder(
            @RequestParam Long orderId,
            @AuthenticationPrincipal User user
    ) {
        orderService.cancelOrder(orderId, user);
        return ResponseEntity.ok(SuccessResponse.ok("Order cancelled successfully"));

    }


    @DeleteMapping("/cancel-many")
    public ResponseEntity<?> cancelOrder(
            @RequestParam List<Long> orderIds,
            @AuthenticationPrincipal User user
    ) {
        orderService.cancelManyOrder(orderIds, user);
        return ResponseEntity.ok(SuccessResponse.ok("Orders cancelled successfully"));

    }

    @GetMapping("/my-orders")
    public ResponseEntity<?> getUserOrders(
            @RequestParam(required = false) String search,
            @RequestParam(required = false) Status status,
            @RequestParam(required = false) String fromDate,
            @RequestParam(required = false) String toDate,
            @AuthenticationPrincipal User user
    ){


        OrderFilterRequest filterRequest = OrderFilterRequest.builder()
                .search(search)
                .status(status!=null ? status.name(): null  )
                .fromDate(fromDate!=null ? LocalDateTime.parse(fromDate) : null)
                .toDate(toDate != null ? LocalDateTime.parse(toDate) : null)
                .build();
        return ResponseEntity.ok(orderService.getUserOrders( filterRequest, user));
    }

   @GetMapping("/all-orders-admin")
   @PreAuthorize("hasRole('ADMIN')")
   @Operation(summary = "Get all orders only Admins")
    public ResponseEntity<?> getAllOrders(
           @RequestParam(required = false) String search,
           @RequestParam(required = false) Status status,
           @RequestParam(required = false) String fromDate,
           @RequestParam(required = false) String toDate

    ){
       OrderFilterRequest filterRequest = OrderFilterRequest.builder()
               .search(search)
               .status(status!=null ? status.name(): null  )
               .fromDate(fromDate!=null ? LocalDateTime.parse(fromDate) : null)
               .toDate(toDate != null ? LocalDateTime.parse(toDate) : null)
               .build();

        return ResponseEntity.ok(orderService.getAllOrders(filterRequest));
    }
}
