package com.example.service;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

import com.example.model.UserData;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class UserService {

    private Map<Long, UserData> users = new HashMap<>();
    private AtomicLong counter = new AtomicLong();

    public UserData createUser(UserData user) {
        user.id = counter.incrementAndGet();
        users.put(user.id, user);
        return user;
    }

    public Collection<UserData> getAllUsers() {
        return users.values();
    }

    public UserData getUser(Long id) {
        return users.get(id);
    }
    public UserData updateUser(Long id, UserData user) {
    if (!users.containsKey(id)) {
        throw new RuntimeException("User not found");
    }
    user.id = id;
    users.put(id, user);
    return user;
}

public void deleteUser(Long id) {
    if (!users.containsKey(id)) {
        throw new RuntimeException("User not found");
    }
    users.remove(id);
}
}