package com.example.demo.service;

import java.math.BigDecimal;

public final class ShippingPolicy {

    public static BigDecimal feeFor(BigDecimal subtotal) {
        if (subtotal.compareTo(BigDecimal.valueOf(5000)) >= 0) return BigDecimal.ZERO;
        if (subtotal.compareTo(BigDecimal.valueOf(1000)) >= 0) return BigDecimal.valueOf(200);
        return BigDecimal.valueOf(370);
    }
}