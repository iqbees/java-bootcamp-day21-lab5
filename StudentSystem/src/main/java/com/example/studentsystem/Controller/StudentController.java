package com.example.studentsystem.Controller;

import com.example.studentsystem.Api.ApiResponse;
import com.example.studentsystem.Model.Student;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/student")
public class StudentController {

    private final List<Student> students = new ArrayList<>();

    @PostMapping("/add")
    public ApiResponse addStudent(@RequestBody Student student) {
        for (Student s : students) {
            if (s.getId().equals(student.getId())) {
                return new ApiResponse("A student with that id already exists");
            }
        }

        students.add(student);
        return new ApiResponse("Student added successfully");
    }

    @GetMapping("/get")
    public List<Student> getStudents() {
        return students;
    }

    @PutMapping("/update/{id}")
    public ApiResponse updateStudent(@PathVariable String id, @RequestBody Student student) {
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getId().equals(id)) {
                student.setId(id);
                students.set(i, student);
                return new ApiResponse("Student updated successfully");
            }
        }
        return new ApiResponse("Student with that id not found");
    }

    @DeleteMapping("/delete/{id}")
    public ApiResponse deleteStudent(@PathVariable String id) {
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getId().equals(id)) {
                students.remove(i);
                return new ApiResponse("Student deleted successfully");
            }
        }
        return new ApiResponse("Student with that id not found");
    }

    @GetMapping("/get-grouped-by-honor")
    public Map<String, List<Student>> getStudentsGroupedByHonor() {
        List<Student> firstClass = new ArrayList<>();
        List<Student> secondClass = new ArrayList<>();
        List<Student> notClassified = new ArrayList<>();

        for (Student student : students) {
            if (student.getGpa() >= 4.75) {
                firstClass.add(student);
            } else if (student.getGpa() >= 4.25) {
                secondClass.add(student);
            } else {
                notClassified.add(student);
            }
        }

        Map<String, List<Student>> map = new HashMap<>();
        map.put("firstClass", firstClass);
        map.put("secondClass", secondClass);
        map.put("notClassified", notClassified);
        return map;
    }

    @GetMapping("/get-with-gpa-greater-than-average")
    public List<Student> getStudentsWithGpaGreaterThanAverage() {
        double averageGpa = calculateAverageGpa();
        List<Student> list = new ArrayList<>();
        for (Student student : students) {
            if (student.getGpa() > averageGpa) {
                list.add(student);
            }
        }
        return list;
    }

    private double calculateAverageGpa() {
        double sum = 0;
        for (Student student : students) {
            sum += student.getGpa();
        }
        return sum / students.size();
    }
}