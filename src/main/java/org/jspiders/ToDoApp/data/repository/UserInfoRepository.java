package org.jspiders.ToDoApp.data.repository;

import org.jspiders.ToDoApp.data.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

    @Repository
    public interface UserInfoRepository extends JpaRepository<UserEntity,Long> {
    }
