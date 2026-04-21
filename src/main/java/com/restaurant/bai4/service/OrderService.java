package com.restaurant.bai4.service;

import org.springframework.stereotype.Service;

@Service("orderServiceBai3")
public class OrderService {
    public String getOrderDetailById(Long id) {
        return "Chi tiết đơn hàng số " + id;
    }
}