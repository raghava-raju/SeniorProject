package org.jspiders.ToDoApp.data.dto;

import lombok.Data;

@Data
public class CommentDTO {
    private String text;
    private Long userId;
}
