package com.isaactreinos.api.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.Set;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ClassDTO {
    private Long id;
    private String name;
    private String description;
    private Integer maxStudents;
    private Integer currentStudents;
    private Set<UserDTO> students;
    private Boolean active;
    private LocalDateTime createdAt;
}
