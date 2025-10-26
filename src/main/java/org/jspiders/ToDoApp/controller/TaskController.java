package org.jspiders.ToDoApp.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.jspiders.ToDoApp.data.dto.CommentDTO;
import org.jspiders.ToDoApp.data.dto.CommonResponse;
import org.jspiders.ToDoApp.data.entity.CommentEntity;
import org.jspiders.ToDoApp.data.entity.TagEntity;
import org.jspiders.ToDoApp.data.entity.TaskEntity;
import org.jspiders.ToDoApp.data.entity.UserEntity;
import org.jspiders.ToDoApp.service.TaskService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class    TaskController {

    private final TaskService taskService;

    @PostMapping("/work")
    public ResponseEntity<CommonResponse> createUser(@RequestBody UserEntity user) {
        return taskService.createUser(user);
    }

    @GetMapping
    public List<UserEntity> getAllUsers() {
        return taskService.getAllUsers();
    }

    @PostMapping("/tasks")
    public ResponseEntity<CommonResponse> createTask(@Valid @RequestBody TaskEntity task) {
        return taskService.createTask(task);
    }

    @GetMapping("tasks")
    public List<TaskEntity> getAllTasks() {
        return taskService.getAllTasks();
    }


    @PostMapping("/tasks/{taskId}/comments")
    public ResponseEntity<CommonResponse> addCommentToTask(
            @PathVariable Long taskId,
            @RequestBody CommentDTO commentDTO) {
        return taskService.addComment(taskId,commentDTO);
    }



    @GetMapping("/tasks/{taskId}/comments")
    public List<CommentEntity> getCommentsForTask(@PathVariable Long taskId) {
        return taskService.getCommentsByTask(taskId);
    }

    @PostMapping("/tags")
    public ResponseEntity<CommonResponse> createTag(@RequestBody TagEntity tag) {
        return taskService.createTag(tag);
    }

    @GetMapping("/tags")
    public ResponseEntity<List<TagEntity>> getAllTags() {
        return taskService.getAllTags();
    }


}
