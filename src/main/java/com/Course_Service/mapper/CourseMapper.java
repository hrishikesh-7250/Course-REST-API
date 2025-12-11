package com.Course_Service.mapper;

import com.Course_Service.Entity.Course;
import com.Course_Service.dto.CourseRequestDTO;
import com.Course_Service.dto.CourseResponseDTO;

public class CourseMapper {

    // Convert DTO → Entity
    public static Course toEntity(CourseRequestDTO dto) {
        Course course = new com.Course_Service.Entity.Course();
        course.setCode(dto.getCode());
        course.setTitle(dto.getTitle());
        course.setDescription(dto.getDescription());
        course.setDurationHours(dto.getDurationHours());
        course.setFee(dto.getFee());
        return course;
    }

    // Convert Entity → DTO
    public static CourseResponseDTO toDto(Course c) {
        CourseResponseDTO dto = new CourseResponseDTO();
        dto.setId(c.getId());
        dto.setCode(c.getCode());
        dto.setTitle(c.getTitle());
        dto.setDescription(c.getDescription());
        dto.setDurationHours(c.getDurationHours());
        dto.setFee(c.getFee());
        return dto;
    }
}
