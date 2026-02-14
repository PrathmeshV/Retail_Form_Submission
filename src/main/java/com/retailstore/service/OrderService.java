package com.retailstore.service;

import com.retailstore.entity.Company;
import com.retailstore.entity.OrderItem;
import com.retailstore.entity.PurchaseOrder;
import com.retailstore.repository.CompanyRepository;
import com.retailstore.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private CompanyRepository companyRepository;

    @Transactional
    public PurchaseOrder createOrder(PurchaseOrder order) {
        // calculate totals and gst
        BigDecimal total = BigDecimal.ZERO;
        for (OrderItem item : order.getItems()) {
            item.setTotal(item.getPricePerUnit().multiply(BigDecimal.valueOf(item.getQuantity())));
            total = total.add(item.getTotal());
            item.setOrder(order);
        }
        order.setTotalAmount(total);
        order.setGstAmount(total.multiply(BigDecimal.valueOf(0.18))); // 18% GST sample
        order.setPurchaseDate(Instant.now());
        if (order.getCompany() != null) {
            Company c = companyRepository.save(order.getCompany());
            order.setCompany(c);
        }
        order.setInvoiceNumber("INV-" + UUID.randomUUID().toString());
        order.setPaymentStatus("PENDING");
        return orderRepository.save(order);
    }

    public List<PurchaseOrder> listOrders(int page, int size) {
        return orderRepository.findAll().subList(Math.min(page * size, (int) orderRepository.count()),
                Math.min((page + 1) * size, (int) orderRepository.count()));
    }
}
