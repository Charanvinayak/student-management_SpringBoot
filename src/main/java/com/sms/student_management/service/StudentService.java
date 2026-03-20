package com.sms.student_management.service;

import com.sms.student_management.model.Student;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    private final List<Student> studentList = new ArrayList<>();
    private long id = 1;

    public Student addStudent(Student student) {
        student.setId(id++);
        studentList.add(student);
        return student;
    }

    public List<Student> getAllStudents() {
        return studentList;
    }

    public List<Student> searchByName(String name) {
        List<Student> result = new ArrayList<>();
        for(Student student : studentList){
            if(student.getName().equalsIgnoreCase(name.toLowerCase())){
                result.add(student);
            }
        }
        return result;
    }

    public Optional<Student> getStudentById(Long id){
        return studentList.stream().filter(student -> student.getId() == id).findFirst();
    }

    public Integer getCount() {
        return studentList.size();
    }

    public String deleteStudent(Long id) throws Exception {
        boolean isDeleted = studentList.removeIf(student -> student.getId() == id);
        if(isDeleted){
            return "Student deleted successfully";
        }
        else{
            throw new RuntimeException("Student not found");
        }
    }

    public Student updateStudent(Long id, Student student) {
        for(Student s : studentList){
            if(s.getId() == id){
                s.setName(student.getName());
                s.setAge(student.getAge());
                s.setMarks(student.getMarks());
                s.setGrade(student.getGrade());
                return s;
            }
        }

        throw new RuntimeException("Student not found");
    }
}
