package org.jspiders.ToDoApp.data.repository;

import org.jspiders.ToDoApp.data.entity.CommentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CommentInfoRepository extends JpaRepository<CommentEntity,Long> {
    List<CommentEntity> findByTaskId(Long taskId);
}
