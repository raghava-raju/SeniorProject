package org.jspiders.ToDoApp.data.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Data;
import org.springframework.scheduling.config.Task;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "tag_info")
@Data
public class TagEntity {
    @Id
    @GeneratedValue
    private Long id;
    private String name;



    @ManyToMany(mappedBy = "tags")
    @JsonIgnore
    private List<TaskEntity> tasks;

}
