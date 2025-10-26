package org.jspiders.ToDoApp.service;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.jspiders.ToDoApp.data.dto.CommentDTO;
import org.jspiders.ToDoApp.data.dto.CommonResponse;
import org.jspiders.ToDoApp.data.entity.CommentEntity;
import org.jspiders.ToDoApp.data.entity.TagEntity;
import org.jspiders.ToDoApp.data.entity.TaskEntity;
import org.jspiders.ToDoApp.data.entity.UserEntity;
import org.jspiders.ToDoApp.data.repository.CommentInfoRepository;
import org.jspiders.ToDoApp.data.repository.TagInfoRepository;
import org.jspiders.ToDoApp.data.repository.TaskInfoRepository;
import org.jspiders.ToDoApp.data.repository.UserInfoRepository;
import org.jspiders.ToDoApp.utils.ResponseUtil;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
@RequiredArgsConstructor
@Service
public class TaskService {

    private final TaskInfoRepository taskRepository;

    private final UserInfoRepository userRepository;

    private final CommentInfoRepository commentInfoRepository;

    private final TagInfoRepository tagRepository;


    public ResponseEntity<CommonResponse> createUser(UserEntity entity) {
            UserEntity userEntity1 = userRepository.save(entity);

            ResponseEntity<CommonResponse> response = ResponseUtil.getOkResponse("user created successfully", entity);
        return response;

    }



    public ResponseEntity<CommonResponse> createTask(@Valid TaskEntity taskEntity) {
        TaskEntity taskEntity1= taskRepository.save(taskEntity);
        ResponseEntity<CommonResponse> response = ResponseUtil.getOkResponse("Task created successfully", taskEntity);
        return response;

    }


    public List<UserEntity> getAllUsers() {
        return userRepository.findAll();
    }

    public List<TaskEntity> getAllTasks() {
        return taskRepository.findAll();
    }

//    public ResponseEntity<CommonResponse> addComment(Long taskId, CommentEntity comment) {
//        CommentEntity commentEntity = commentInfoRepository.save(comment);
//        ResponseEntity<CommonResponse> response = ResponseUtil.getOkResponse("comment addedd successfully",comment);
//
//        return response;
//    }

    public ResponseEntity<CommonResponse> addComment(Long taskId, CommentDTO commentRequest) {
        TaskEntity task = taskRepository.findById(taskId)
                .orElseThrow(() -> new RuntimeException("Task not found"));

        UserEntity user = userRepository.findById(commentRequest.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        CommentEntity comment = new CommentEntity();
        comment.setText(commentRequest.getText());
        comment.setTask(task);
        comment.setUser(user);

        CommentEntity savedComment = commentInfoRepository.save(comment);

        return ResponseUtil.getOkResponse("Comment added successfully", savedComment);
    }
    public List<CommentEntity> getCommentsByTask(Long taskId) {
        return commentInfoRepository.findByTaskId(taskId);
    }


    public ResponseEntity<CommonResponse> createTag(TagEntity tag) {
        TagEntity tagEntity = tagRepository.save(tag);
        ResponseEntity<CommonResponse> response = ResponseUtil.getOkResponse("tags are created",tag);
        return response;
    }

    public ResponseEntity<List<TagEntity>> getAllTags() {
        List<TagEntity> tags = tagRepository.findAll();
        return ResponseEntity.ok(tags); // ✅ now it returns ResponseEntity
    }
}
