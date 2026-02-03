package com.pickle_shop.pickle.repo;


import com.pickle_shop.pickle.model.OrderEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<OrderEntity, Long> {}
