package com.sample.redis.com.redis.dao;

import com.sample.redis.com.redis.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Repository;

import java.util.Map;

@Repository
public class UserDao {
    @Autowired
    private RedisTemplate<String,Object> redisTemplate;
    private static final String KEY="USER";

//    save user
    public User save(User user){
        redisTemplate.opsForHash().put(KEY,user.getUserId(),user);
        return user;
    }

    public User get(String userId){
        return (User) redisTemplate.opsForHash().get(KEY,userId);
    }

    public Map<Object,Object> findAll(){
        return redisTemplate.opsForHash().entries(KEY);
    }

//    delete
    public void delete(String userID){
        redisTemplate.opsForHash().delete(KEY,userID);
    }

}
