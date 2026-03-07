package com.example.RestAssessment.service;

import com.example.RestAssessment.dto.CourseRequestDTO;
import com.example.RestAssessment.dto.CourseResponseDTO;
import com.example.RestAssessment.entity.Course;
import com.example.RestAssessment.entity.User;
import com.example.RestAssessment.repository.CourseRepository;
import com.example.RestAssessment.repository.UserRepository;
import org.springframework.cache.annotation.Cacheable;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class CourseService {

    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ModelMapper modelMapper;

    @CacheEvict(value = "courses", allEntries = true)
    public CourseResponseDTO createCourse(Long instructorId, CourseRequestDTO dto){

        User instructor = userRepository.findById(instructorId)
                .orElseThrow(() -> new RuntimeException("Instructor not found"));

        Course course = modelMapper.map(dto, Course.class);

        course.setInstructor(instructor);
        course.setCreatedAt(LocalDateTime.now());

        Course savedCourse = courseRepository.save(course);

        return modelMapper.map(savedCourse, CourseResponseDTO.class);
    }


    public CourseResponseDTO getCourseById(Long id){

        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        return modelMapper.map(course, CourseResponseDTO.class);
    }


    @CacheEvict(value = "courses", allEntries = true)
    public void deleteCourse(Long id){

        courseRepository.deleteById(id);
    }
//    @Cacheable(value = "courses")
//    public Page<CourseResponseDTO> getAllCourses(Pageable pageable){
//        return courseRepository.findAll(pageable)
//                .map(course-> modelMapper.map(course, CourseResponseDTO.class));
//    }
    @Cacheable(value = "courses", key = "#pageable.pageNumber")
    public Page<CourseResponseDTO> getAllCourses(Pageable pageable){

        return courseRepository.findAll(pageable)
                .map(course -> {

                    CourseResponseDTO dto = modelMapper.map(course, CourseResponseDTO.class);

                    dto.setInstructorName(course.getInstructor().getFullName());

                    return dto;
                });
    }

    @CacheEvict(value = "courses", allEntries = true)
    public CourseResponseDTO updateCourse(Long courseId, CourseRequestDTO dto){

        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        course.setTitle(dto.getTitle());
        course.setDescription(dto.getDescription());
        course.setPrice(dto.getPrice());
        course.setDuration(dto.getDuration());
        course.setLevel(dto.getLevel());

        Course updated = courseRepository.save(course);

        return modelMapper.map(updated, CourseResponseDTO.class);
    }
}