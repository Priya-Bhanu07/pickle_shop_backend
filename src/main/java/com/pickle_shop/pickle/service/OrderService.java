package com.pickle_shop.pickle.service;




import com.pickle_shop.pickle.dto.OrderRequest;
import com.pickle_shop.pickle.model.Customer;
import com.pickle_shop.pickle.model.OrderEntity;
import com.pickle_shop.pickle.model.OrderStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.pickle_shop.pickle.repo.OrderRepository;

@Service
public class OrderService {
    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @Transactional
    public OrderEntity placeOrder(OrderRequest req) {
        // In real app fetch product price from DB. For now use a simple rule:
        int pricePerUnit = req.getPrice(); // or pass product price from frontend
        int qty = req.getQuantity() == null ? 1 : req.getQuantity();
        int total = pricePerUnit * qty;

        Customer customer = new Customer();
        customer.setName(req.getCustomerName());
        customer.setPhone(req.getPhone());
        customer.setEmail(req.getEmail());
        customer.setAddress(req.getAddress());

        OrderEntity order = new OrderEntity();
        order.setProductId(req.getProductId());
        order.setQuantity(qty);
        order.setTotalPrice(req.getPrice());
        order.setCustomer(customer);
        order.setStatus(OrderStatus.PLACED);
        return orderRepository.save(order);
    }

    @Transactional
    public OrderEntity updateOrderStatus(Long orderId, OrderStatus status) {
        OrderEntity order = orderRepository
                .findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        order.setStatus(status);
        return orderRepository.save(order);
    }

}
