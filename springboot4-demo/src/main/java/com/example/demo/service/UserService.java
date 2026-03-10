package com.example.demo.service;

import com.example.demo.model.User;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/**
 * 用户服务层
 */
@Service
public class UserService {

    private final ConcurrentHashMap<Long, User> userMap = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public UserService() {
        // 初始化一些示例数据
        saveUser(new User(null, "张三", "zhangsan@example.com", "管理员用户"));
        saveUser(new User(null, "李四", "lisi@example.com", "普通用户"));
        saveUser(new User(null, "王五", "wangwu@example.com", "测试用户"));
    }

    public List<User> getAllUsers() {
        return new ArrayList<>(userMap.values());
    }

    public Optional<User> getUserById(Long id) {
        return Optional.ofNullable(userMap.get(id));
    }

    public User saveUser(User user) {
        if (user.getId() == null) {
            user.setId(idGenerator.getAndIncrement());
        }
        userMap.put(user.getId(), user);
        return user;
    }

    public boolean deleteUser(Long id) {
        return userMap.remove(id) != null;
    }

    public List<User> searchUsersByName(String name) {
        return userMap.values().stream()
                .filter(user -> user.getName().contains(name))
                .toList();
    }
}
