package com.datsneaker.service;

import com.datsneaker.entity.*;
import com.datsneaker.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.util.Map;

@Service
public class OrderService {
    private final OrderRepository orderRepository;
    private final OrderItemRepository itemRepository;
    private final ProductRepository productRepository;

    public OrderService(OrderRepository orderRepository, OrderItemRepository itemRepository,
                        ProductRepository productRepository) {
        this.orderRepository = orderRepository;
        this.itemRepository = itemRepository;
        this.productRepository = productRepository;
    }

    @Transactional
    public CustomerOrder create(Account account, String receiver, String phone, String address,
                                String note, Map<Long, Integer> cart, Map<Long, Integer> sizes) {
        if (cart == null || cart.isEmpty()) throw new IllegalArgumentException("Giỏ hàng đang trống");
        CustomerOrder order = new CustomerOrder();
        order.setAccount(account);
        order.setReceiverName(receiver);
        order.setPhone(phone);
        order.setAddress(address);
        order.setNote(note);
        BigDecimal total = BigDecimal.ZERO;
        order = orderRepository.save(order);

        for (Map.Entry<Long, Integer> entry : cart.entrySet()) {
            Product product = productRepository.findById(entry.getKey())
                    .orElseThrow(() -> new IllegalArgumentException("Sản phẩm không tồn tại"));
            int quantity = entry.getValue();
            if (quantity < 1 || product.getStock() < quantity)
                throw new IllegalArgumentException("Số lượng tồn kho không đủ: " + product.getName());

            OrderItem item = new OrderItem();
            item.setOrder(order);
            item.setProduct(product);
            item.setProductName(product.getName());
            item.setSize(sizes.getOrDefault(product.getId(), 40));
            item.setQuantity(quantity);
            item.setPrice(product.getPrice());
            itemRepository.save(item);

            total = total.add(product.getPrice().multiply(BigDecimal.valueOf(quantity)));
            product.setStock(product.getStock() - quantity);
            productRepository.save(product);
        }
        order.setTotal(total);
        return orderRepository.save(order);
    }
}
