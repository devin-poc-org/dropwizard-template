package com.ganesha.service.userService;

import com.ganesha.model.User;
import javax.inject.Singleton;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Created by bhargav.naik on 14/09/16.
 * 
 * UserService implementation using in-memory cache (ConcurrentHashMap)
 * This stores user data in memory and will be replaced with database persistence
 */

@Singleton
public class UserService implements IUserService {
    
    private final Map<String, User> userCache = new ConcurrentHashMap<>();
    
    public UserService() {
        User user1 = new User("1", "John Doe", "john.doe@example.com", "admin");
        User user2 = new User("2", "Jane Smith", "jane.smith@example.com", "user");
        User user3 = new User("3", "Bob Johnson", "bob.johnson@example.com", "user");
        
        userCache.put(user1.getId(), user1);
        userCache.put(user2.getId(), user2);
        userCache.put(user3.getId(), user3);
    }
    
    @Override
    public Optional<User> get(String id) {
        return Optional.ofNullable(userCache.get(id));
    }
    
    @Override
    public User create(User user) {
        if (user.getId() == null || user.getId().isEmpty()) {
            user.setId(UUID.randomUUID().toString());
        }
        userCache.put(user.getId(), user);
        return user;
    }
    
    @Override
    public User update(String id, User user) {
        if (!userCache.containsKey(id)) {
            return null;
        }
        user.setId(id);
        userCache.put(id, user);
        return user;
    }
    
    @Override
    public boolean delete(String id) {
        return userCache.remove(id) != null;
    }
    
    @Override
    public List<User> getAll() {
        return new ArrayList<>(userCache.values());
    }
}
