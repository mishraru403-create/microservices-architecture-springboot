package com.techcorp.ecommerce.payment;

import com.techcorp.ecommerce.customer.CustomerResponse;
import com.techcorp.ecommerce.order.PaymentMethod;

import java.math.BigDecimal;

public record PaymentRequest(
    BigDecimal amount,
    PaymentMethod paymentMethod,
    Integer orderId,
    String orderReference,
    CustomerResponse customer
) {
}
