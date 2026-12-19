package com.dresskart.repo;
import com.dresskart.model.ShopOrder;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
public interface OrderRepository extends JpaRepository<ShopOrder,Long>{List<ShopOrder> findByCustomerEmailOrderByCreatedAtDesc(String email);}