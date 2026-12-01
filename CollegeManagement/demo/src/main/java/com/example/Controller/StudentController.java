
package com.college.student.controller;

import com.college.student.model.Student;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final ArrayList<Student> students = new ArrayList<>();

    public StudentController() {
        students.add(new Student(101, "Rahul", 21,
                "Male", "CSE", "rahul@gmail.com", 85.5));

        students.add(new Student(102, "Priya", 20,
                "Female", "ECE", "priya@gmail.com", 92.0));

        students.add(new Student(103, "Arjun", 22,
                "Male", "CSE", "arjun@gmail.com", 78.5));
    }

    @GetMapping
    public ArrayList<Student> getAllStudents() {
        return students;
    }

    @GetMapping("/{id}")
    public String getStudentById(@PathVariable int id) {
        for (Student s : students) {
            if (s.getStudentId() == id) {
                return s.displayDetails();
            }
        }

        return "Student not found";
    }

    @GetMapping("/department")
    public List<Student> getByDepartment(
            @RequestParam String name) {

        return students.stream()
                .filter(s -> s.getDepartment()
                        .equalsIgnoreCase(name))
                .toList();
    }

    @GetMapping("/search")
    public List<Student> searchByName(
            @RequestParam String name) {

        return students.stream()
                .filter(s -> s.getStudentName()
                        .toLowerCase()
                        .contains(name.toLowerCase()))
                .toList();
    }

    @GetMapping("/filter")
    public List<Student> filterByMarks(
            @RequestParam double minMarks) {

        return students.stream()
                .filter(s -> s.getMarks() > minMarks)
                .toList();
    }

    @PostMapping
    public String addStudent(@RequestBody Student student) {

        for (Student s : students) {
            if (s.getStudentId() == student.getStudentId()) {
                return "Student ID already exists";
            }
        }

        students.add(student);

        return "Student added successfully";
    }

    @PutMapping("/{id}")
    public String updateStudent(
            @PathVariable int id,
            @RequestBody Student student) {

        for (Student s : students) {
            if (s.getStudentId() == id) {
                s.setStudentName(student.getStudentName());
                s.setAge(student.getAge());
                s.setGender(student.getGender());
                s.setDepartment(student.getDepartment());
                s.setEmail(student.getEmail());
                s.setMarks(student.getMarks());

                return "Student updated successfully";
            }
        }

        return "Student not found";
    }

    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable int id) {

        for (Student s : students) {
            if (s.getStudentId() == id) {
                students.remove(s);
                return "Student deleted successfully";
            }
        }

        return "Student not found";
    }

    @GetMapping("/count")
    public String countStudents() {
        return "Total students: " + students.size();
    }

    @GetMapping("/above90")
    public List<Student> getAbove90() {
        return students.stream()
                .filter(s -> s.getMarks() > 90)
                .toList();
    }

    @GetMapping("/department-gender")
    public List<Student> getByDepartmentAndGender(
            @RequestParam String department,
            @RequestParam String gender) {

        return students.stream()
                .filter(s -> s.getDepartment()
                        .equalsIgnoreCase(department))
                .filter(s -> s.getGender()
                        .equalsIgnoreCase(gender))
                .toList();
    }

    @GetMapping("/topper")
    public String getTopper() {

        if (students.isEmpty()) {
            return "No students available";
        }

        Student topper = students.get(0);

        for (Student s : students) {
            if (s.getMarks() > topper.getMarks()) {
                topper = s;
            }
        }

        return topper.displayDetails();
    }

    @GetMapping("/average")
    public String getAverageMarks() {

        if (students.isEmpty()) {
            return "No students available";
        }

        double total = 0;

        for (Student s : students) {
            total += s.getMarks();
        }

        double average = total / students.size();

        return "Average marks: " + average;
    }
}
