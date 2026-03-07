package com.example.demo.service;

import com.example.demo.model.Student;
import com.example.demo.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService{

    private final StudentRepository studentRepository;
    StudentService(StudentRepository studentRepository)
    {
        this.studentRepository=studentRepository;
    }
    public void saveStudent(Student student){
        studentRepository.save(student);
    }
    public List<Student> getAllStudents(){
        return studentRepository.findAll();
    }
    public Student getStudentById(Long id) {
        return studentRepository.findById(id).orElse(null);
    }
	public void deleteStudent(Long id){
        studentRepository.deleteById(id);
    }
	public long getTotalStudents(){
        return studentRepository.count();
    }

}
