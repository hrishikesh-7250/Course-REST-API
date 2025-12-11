package com.Course_Service.controller;

import com.Course_Service.dto.CourseRequestDTO;
import com.Course_Service.dto.CourseResponseDTO;
import com.Course_Service.service.CourseService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/v1/courses")
public class CourseController {

    private final CourseService service;

    public CourseController(CourseService service) {
        this.service = service;
    }


    @PostMapping
    public ResponseEntity<CourseResponseDTO> create(@Valid @RequestBody CourseRequestDTO request)
    {
        var created=service.createCourse(request);
        return ResponseEntity.created(URI.create("/api/v1/course/"+created.getId())).body(created);


    }
    @GetMapping("/{id}")
    public ResponseEntity<CourseResponseDTO> get(@PathVariable Long id)
    {
        return ResponseEntity.ok(service.getCourse(id));
    }

    @GetMapping
    public ResponseEntity<List<CourseResponseDTO>> list(){
        return ResponseEntity.ok(service.listCourses());
    }

    @PutMapping("/{id}")
    public ResponseEntity<CourseResponseDTO> update(@PathVariable Long id,@RequestBody CourseRequestDTO requestDTO)
    {
        return ResponseEntity.ok(service.updateCourse(id,requestDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        service.deleteCourse(id);
        return ResponseEntity.noContent().build();

    }
}
