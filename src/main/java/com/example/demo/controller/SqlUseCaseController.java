package com.example.demo.controller;

import com.example.demo.model.Customer;
import com.example.demo.model.Product;
import com.example.demo.service.SqlUseCaseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class SqlUseCaseController {

    @Autowired
    private SqlUseCaseService sqlUseCaseService;

    @GetMapping("rest/api/findTopSellingProducts")
    public List<Product> findTopSellingProducts(){
        return sqlUseCaseService.findTopSellingProducts();
    }

    @GetMapping("rest/api/findMostValuableCustomers")
    public List<Object []> findMostValuableCustomers(){
        return  sqlUseCaseService.findMostValuableCustomers();
    }

    @GetMapping("rest/api/getMonthlyRevenue")
    public List<Object []> getMonthlyRevenue(){
        return sqlUseCaseService.getMonthlyRevenue();
    }

    @GetMapping("rest/api/getCategoryWiseSales")
    public List<Object []>getCategoryWiseSales(){
        return sqlUseCaseService.getCategoryWiseSales();
    }

    @GetMapping("rest/api/findCustomersWithNoOrders")
    public List<Customer>findCustomersWithNoOrders(){
        return sqlUseCaseService.findCustomersWithNoOrders();
    }
}
