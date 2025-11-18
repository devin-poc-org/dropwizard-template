package com.ganesha.service.userService;

import com.ganesha.model.User;
import java.util.List;
import java.util.Optional;

/**
 * Created by bhargav.naik on 14/09/16.
 */
public interface IUserService {
    Optional<User> get(String id);
    User create(User user);
    User update(String id, User user);
    boolean delete(String id);
    List<User> getAll();
}
