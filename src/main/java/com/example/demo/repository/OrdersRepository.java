package com.example.demo.repository;

import com.example.demo.model.Customer;
import com.example.demo.model.OrderItem;
import com.example.demo.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrdersRepository extends JpaRepository<OrderItem,Long> {


    @Query("SELECT oi.product, SUM(oi.quantity) FROM OrderItem oi GROUP BY oi.product ORDER BY SUM(oi.quantity) DESC")
    public List<Product> findTopSellingProducts();

    @Query("""
    SELECT o.customer.name, SUM(oi.quantity * p.price)
    FROM OrderItem oi
    JOIN oi.order o
    JOIN oi.product p
    GROUP BY o.customer.name
    ORDER BY SUM(oi.quantity * p.price) DESC
""")
    List<Object[]> findMostValuableCustomers();

    @Query("""
    SELECT FUNCTION('MONTH', o.date),
           SUM(oi.quantity * p.price)
    FROM OrderItem oi
    JOIN oi.order o
    JOIN oi.product p
    GROUP BY FUNCTION('MONTH', o.date)
    ORDER BY FUNCTION('MONTH', o.date)
""")
    List<Object[]> getMonthlyRevenue();

    @Query("""
    SELECT p.category, SUM(oi.quantity * p.price)
    FROM OrderItem oi
    JOIN oi.product p
    GROUP BY p.category
""")
    List<Object[]> getCategoryWiseSales();

    @Query("""
    SELECT c
    FROM Customer c
    WHERE c.customerId NOT IN (
        SELECT o.customer.customerId FROM Orders o
    )
""")
    List<Customer> findCustomersWithNoOrders();
}
