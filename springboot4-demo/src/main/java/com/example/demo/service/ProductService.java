package com.example.demo.service;

import com.example.demo.model.Product;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

/**
 * 商品服务
 */
@Service
public class ProductService {

    private final Map<Long, Product> products = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public ProductService() {
        // 初始化一些测试数据
        initTestData();
    }

    private void initTestData() {
        createProduct(new Product("笔记本电脑", "高性能笔记本电脑，16GB内存，512GB固态硬盘", new java.math.BigDecimal("5999.00"), 50, "电子产品", true));
        createProduct(new Product("无线鼠标", "人体工学设计，2.4G无线连接", new java.math.BigDecimal("99.00"), 200, "电子产品", true));
        createProduct(new Product("机械键盘", "青轴，RGB背光，87键", new java.math.BigDecimal("299.00"), 150, "电子产品", true));
        createProduct(new Product("USB数据线", "Type-C接口，快充支持", new java.math.BigDecimal("29.90"), 500, "配件", true));
        createProduct(new Product("手机支架", "铝合金材质，可调节角度", new java.math.BigDecimal("59.00"), 300, "配件", true));
    }

    public List<Product> getAllProducts() {
        return products.values().stream()
                .filter(Product::getActive)
                .collect(Collectors.toList());
    }

    public Product getProductById(Long id) {
        Product product = products.get(id);
        return (product != null && product.getActive()) ? product : null;
    }

    public Product createProduct(Product product) {
        Long id = idGenerator.getAndIncrement();
        product.setId(id);
        if (product.getActive() == null) {
            product.setActive(true);
        }
        products.put(id, product);
        return product;
    }

    public Product updateProduct(Long id, Product product) {
        Product existing = products.get(id);
        if (existing == null) {
            return null;
        }
        existing.setName(product.getName());
        existing.setDescription(product.getDescription());
        existing.setPrice(product.getPrice());
        existing.setStock(product.getStock());
        existing.setCategory(product.getCategory());
        if (product.getActive() != null) {
            existing.setActive(product.getActive());
        }
        return existing;
    }

    public boolean deleteProduct(Long id) {
        Product product = products.get(id);
        if (product != null) {
            product.setActive(false);
            return true;
        }
        return false;
    }

    public List<Product> searchProducts(String keyword) {
        String lowerKeyword = keyword.toLowerCase();
        return products.values().stream()
                .filter(p -> p.getActive() &&
                           (p.getName().toLowerCase().contains(lowerKeyword) ||
                            p.getDescription().toLowerCase().contains(lowerKeyword) ||
                            p.getCategory().toLowerCase().contains(lowerKeyword)))
                .collect(Collectors.toList());
    }

    public boolean checkStock(Long productId, Integer quantity) {
        Product product = products.get(productId);
        return product != null && product.getActive() && product.getStock() >= quantity;
    }

    public boolean reduceStock(Long productId, Integer quantity) {
        Product product = products.get(productId);
        if (product != null && product.getActive() && product.getStock() >= quantity) {
            product.setStock(product.getStock() - quantity);
            return true;
        }
        return false;
    }
}
