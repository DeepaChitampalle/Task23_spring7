package com.example.ValidationDemo.service;

import com.example.ValidationDemo.dto.UserRequest;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class UserService {

    private static final Map<Long, UserRequest> userStore = new HashMap<>();

    public UserRequest save(UserRequest user) {
        userStore.put(user.getId(), user);
        return user;
    }

    public List<UserRequest> findAll() {
        return new ArrayList<>(userStore.values());
    }

    public UserRequest findById(Long id) {
        return userStore.get(id);
    }

    public static UserRequest update(Long id, UserRequest user) {
        userStore.put(id, user);
        return user;
    }

    public void delete(Long id) {
        userStore.remove(id);
    }
}
