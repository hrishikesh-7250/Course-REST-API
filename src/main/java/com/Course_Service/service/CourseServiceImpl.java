package com.Course_Service.service;

import com.Course_Service.Entity.Course;
import com.Course_Service.Exception.ResourceNotFoundException;
import com.Course_Service.dto.CourseRequestDTO;
import com.Course_Service.dto.CourseResponseDTO;
import com.Course_Service.mapper.CourseMapper;
import com.Course_Service.repository.CourseRepository;
import jakarta.persistence.Cacheable;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service

public class CourseServiceImpl implements CourseService{
    private static final Logger log = LoggerFactory.getLogger(CourseServiceImpl.class);
    private final CourseRepository repo;

    public CourseServiceImpl(CourseRepository repo) {
        this.repo = repo;
    }

    @Override
    @Transactional
    @CacheEvict(value = "courses", allEntries = true)
    public CourseResponseDTO createCourse(CourseRequestDTO request) {
        log.info("Creating course with code={}",request.getCode());
        if (repo.existsByCode(request.getCode()))
        {
            throw new IllegalArgumentException("Course with code");
        }
        Course course= CourseMapper.toEntity(request);
        Course saved=repo.save(course);
        return CourseMapper.toDto(saved);
    }

    @Override

    public CourseResponseDTO getCourse(Long id) {
        log.info("Fetching course id={}",id);
        Course c=repo.findById(id).orElseThrow(()->new ResourceNotFoundException("Course not found"));
        return CourseMapper.toDto(c);
    }

    @Override
    public CourseResponseDTO updateCourse(Long id, CourseRequestDTO request) {
        log.info("Updating course id={}",id);
        Course c=repo.findById(id).orElseThrow(()->new ResourceNotFoundException("Course not found"));
    c.setTitle(request.getTitle());
    c.setDescription(request.getDescription());
    c.setDurationHours(request.getDurationHours());
    c.setCode(request.getCode());
    c.setFee(request.getFee());
    Course updated=repo.save(c);
    return CourseMapper.toDto(updated);
    }

    @Override
    public void deleteCourse(Long id) {
        log.info("Deleting Course Id={}",id);
        if (!repo.existsById(id)) throw new ResourceNotFoundException("Course Not Found");
        repo.deleteById(id);
    }

    @Override
    public List<CourseResponseDTO> listCourses() {
        log.info("Listing all course");
        return repo.findAll().stream().map(CourseMapper::toDto).collect(Collectors.toList());
    }
}
