package org.jspiders.ToDoApp.data.repository;

import org.jspiders.ToDoApp.data.entity.TaskEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TaskInfoRepository extends JpaRepository<TaskEntity,Long> {
}
