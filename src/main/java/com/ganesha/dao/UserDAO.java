package com.ganesha.dao;

import com.ganesha.model.User;
import org.skife.jdbi.v2.sqlobject.Bind;
import org.skife.jdbi.v2.sqlobject.BindBean;
import org.skife.jdbi.v2.sqlobject.SqlQuery;
import org.skife.jdbi.v2.sqlobject.SqlUpdate;
import org.skife.jdbi.v2.sqlobject.customizers.RegisterMapper;

import java.util.List;

@RegisterMapper(UserMapper.class)
public interface UserDAO {
    
    @SqlQuery("SELECT id, name, email, role, created_at, updated_at FROM users WHERE id = :id")
    User findById(@Bind("id") String id);
    
    @SqlQuery("SELECT id, name, email, role, created_at, updated_at FROM users ORDER BY created_at DESC")
    List<User> findAll();
    
    @SqlUpdate("INSERT INTO users (id, name, email, role, created_at, updated_at) " +
               "VALUES (:id, :name, :email, :role, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP)")
    void insert(@BindBean User user);
    
    @SqlUpdate("UPDATE users SET name = :name, email = :email, role = :role, " +
               "updated_at = CURRENT_TIMESTAMP WHERE id = :id")
    int update(@BindBean User user);
    
    @SqlUpdate("DELETE FROM users WHERE id = :id")
    int delete(@Bind("id") String id);
    
    @SqlQuery("SELECT COUNT(*) FROM users WHERE email = :email AND id != :id")
    int countByEmailExcludingId(@Bind("email") String email, @Bind("id") String id);
}
