package com.Course_Service.service;

import com.Course_Service.dto.CourseRequestDTO;
import com.Course_Service.dto.CourseResponseDTO;

import java.util.List;

public interface CourseService {
    CourseResponseDTO createCourse(CourseRequestDTO request);
    CourseResponseDTO getCourse(Long id);
    CourseResponseDTO updateCourse(Long id, CourseRequestDTO request);
    void deleteCourse(Long id);
    List<CourseResponseDTO> listCourses();
}
