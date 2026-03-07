package com.cap.Repository;

import com.cap.Model.User;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
@Repository
public class UserRepositoryImpl implements UserRepository{
    private List<User>  users = new ArrayList<>();

    UserRepositoryImpl()
    {
        users.add(new User(1L,"John mith","johnmith@example.com"));
        users.add(new User(2L,"Jane Smith","janesmith@example.com"));
    }
    @Override
    public List<User> findAll(){
        return users;    }

    @Override
    public User findById(Long id){
        return users.stream()
                .filter(user->user.getId().equals(id))
                .findFirst()
                .orElse(null);
    }
    @Override
    public void save(User user){
        users.add(user);
    }
}
