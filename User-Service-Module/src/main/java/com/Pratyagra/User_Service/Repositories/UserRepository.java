package com.Pratyagra.User_Service.Repositories;

import com.Pratyagra.User_Service.Entities.User;
import io.lettuce.core.dynamic.annotation.Param;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User,Long> {
    public User save(User user);
    @Query(value = "select u from User u where u.userName = :userName")
    public Optional<User>findByUserName(@Param("userName") String userName);

    @Modifying
    @Transactional
    @Query(value="delete from User u where userId = :userId ")
    public void deleteByUserName(@Param("userId")Long userId);

}
