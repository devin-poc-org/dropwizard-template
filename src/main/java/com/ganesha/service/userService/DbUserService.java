package com.ganesha.service.userService;

import com.ganesha.dao.UserDAO;
import com.ganesha.model.User;

import javax.inject.Inject;
import javax.inject.Singleton;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Singleton
public class DbUserService implements IUserService {
    
    private final UserDAO userDAO;
    
    @Inject
    public DbUserService(UserDAO userDAO) {
        this.userDAO = userDAO;
    }
    
    @Override
    public Optional<User> get(String id) {
        User user = userDAO.findById(id);
        return Optional.ofNullable(user);
    }
    
    @Override
    public User create(User user) {
        if (user.getId() == null || user.getId().isEmpty()) {
            user.setId(UUID.randomUUID().toString());
        }
        
        if (user.getEmail() != null) {
            user.setEmail(user.getEmail().toLowerCase());
        }
        
        userDAO.insert(user);
        return user;
    }
    
    @Override
    public User update(String id, User user) {
        User existing = userDAO.findById(id);
        if (existing == null) {
            return null;
        }
        
        user.setId(id);
        
        if (user.getEmail() != null) {
            user.setEmail(user.getEmail().toLowerCase());
        }
        
        int updated = userDAO.update(user);
        return updated > 0 ? user : null;
    }
    
    @Override
    public boolean delete(String id) {
        int deleted = userDAO.delete(id);
        return deleted > 0;
    }
    
    @Override
    public List<User> getAll() {
        return userDAO.findAll();
    }
}
