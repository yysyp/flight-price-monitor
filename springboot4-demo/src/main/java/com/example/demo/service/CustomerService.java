package com.example.demo.service;

import com.example.demo.model.Customer;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

/**
 * 客户服务
 */
@Service
public class CustomerService {

    private final Map<Long, Customer> customers = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public CustomerService() {
        // 初始化一些测试数据
        initTestData();
    }

    private void initTestData() {
        createCustomer(new Customer("张三", "zhangsan@example.com", "13800138000", "北京市朝阳区"));
        createCustomer(new Customer("李四", "lisi@example.com", "13800138001", "上海市浦东新区"));
        createCustomer(new Customer("王五", "wangwu@example.com", "13800138002", "广州市天河区"));
    }

    public List<Customer> getAllCustomers() {
        return new ArrayList<>(customers.values());
    }

    public Customer getCustomerById(Long id) {
        return customers.get(id);
    }

    public Customer createCustomer(Customer customer) {
        Long id = idGenerator.getAndIncrement();
        customer.setId(id);
        customers.put(id, customer);
        return customer;
    }

    public Customer updateCustomer(Long id, Customer customer) {
        Customer existing = customers.get(id);
        if (existing == null) {
            return null;
        }
        existing.setName(customer.getName());
        existing.setEmail(customer.getEmail());
        existing.setPhone(customer.getPhone());
        existing.setAddress(customer.getAddress());
        return existing;
    }

    public boolean deleteCustomer(Long id) {
        return customers.remove(id) != null;
    }

    public List<Customer> searchCustomers(String keyword) {
        String lowerKeyword = keyword.toLowerCase();
        return customers.values().stream()
                .filter(c -> c.getName().toLowerCase().contains(lowerKeyword) ||
                           c.getEmail().toLowerCase().contains(lowerKeyword) ||
                           c.getPhone().contains(keyword))
                .collect(Collectors.toList());
    }
}
