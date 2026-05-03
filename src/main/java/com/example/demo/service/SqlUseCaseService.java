package com.example.demo.service;

import com.example.demo.model.Customer;
import com.example.demo.model.Product;
import com.example.demo.repository.OrdersRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SqlUseCaseService {

    @Autowired
    private OrdersRepository ordersRepository;

    public List<Product> findTopSellingProducts(){
        return ordersRepository.findTopSellingProducts();
    }

    public List<Object[]> findMostValuableCustomers(){
        return ordersRepository.findMostValuableCustomers();
    }

    public List<Object[]> getMonthlyRevenue(){
        return ordersRepository.getMonthlyRevenue();
    }

    public List<Object[]>getCategoryWiseSales(){
        return ordersRepository.getCategoryWiseSales();
    }

    public List<Customer>findCustomersWithNoOrders(){
        return ordersRepository.findCustomersWithNoOrders();
    }
}
