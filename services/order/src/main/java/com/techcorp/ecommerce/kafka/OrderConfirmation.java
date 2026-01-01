package com.techcorp.ecommerce.kafka;

import com.techcorp.ecommerce.customer.CustomerResponse;
import com.techcorp.ecommerce.order.PaymentMethod;
import com.techcorp.ecommerce.product.PurchaseResponse;

import java.math.BigDecimal;
import java.util.List;

public record OrderConfirmation (
        String orderReference,
        BigDecimal totalAmount,
        PaymentMethod paymentMethod,
        CustomerResponse customer,
        List<PurchaseResponse> products

) {
}
