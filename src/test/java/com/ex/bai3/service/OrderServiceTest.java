package com.ex.bai3.service;

import com.ex.bai3.model.Order;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

class OrderServiceTest {

    private OrderService orderService;

    @BeforeEach
    void setUp() {
        orderService = new OrderService();

        Order order = new Order(
                null,
                "Nguyen Van A",
                "Laptop",
                2,
                2000.0
        );

        orderService.addOrder(order);
    }

    @Test
    void getAllOrders_ReturnNonEmptyList() {
        List<Order> orders = orderService.getAllOrders();

        assertThat(orders).isNotEmpty();
    }

    @Test
    void getOrderById_Found() {
        Order order = orderService.getOrderById(1L);

        assertThat(order.getCustomerName())
                .isEqualTo("Nguyen Van A");
    }

    @Test
    void getOrderById_NotFound_ThrowException() {

        assertThatThrownBy(() ->
                orderService.getOrderById(99L))
                .isInstanceOf(RuntimeException.class)
                .hasMessage("Không tìm thấy đơn hàng");
    }

    @Test
    void addOrder_Success() {

        Order order = new Order(
                null,
                "Tran Van B",
                "Mouse",
                1,
                300.0
        );

        Order savedOrder = orderService.addOrder(order);

        assertThat(savedOrder.getId()).isNotNull();
        assertThat(orderService.getAllOrders()).hasSize(2);
    }

    @Test
    void updateOrder_Success() {

        Order updatedOrder = new Order(
                null,
                "Updated Name",
                "Keyboard",
                5,
                5000.0
        );

        Order result = orderService.updateOrder(1L, updatedOrder);

        assertThat(result.getCustomerName())
                .isEqualTo("Updated Name");

        assertThat(result.getProduct())
                .isEqualTo("Keyboard");
    }

    @Test
    void deleteOrder_RemovesElement() {

        orderService.deleteOrder(1L);

        assertThat(orderService.getAllOrders())
                .isEmpty();
    }
}
