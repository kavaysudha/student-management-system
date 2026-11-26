package com.example.sms.controller;

import com.example.sms.entity.Student;
import com.example.sms.service.StudentService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class StudentController {

    @Autowired
    private StudentService studentService;

   
    @GetMapping("/students")
    public String listStudents(Model model, HttpSession session) {

        if (session.getAttribute("admin") == null) {
            return "redirect:/";
        }

        model.addAttribute("students", studentService.getAllStudents());

        return "index";
    }

    // Add Student Page
    @GetMapping("/students/new")
    public String createStudentForm(Model model, HttpSession session) {

        if (session.getAttribute("admin") == null) {
            return "redirect:/";
        }

        model.addAttribute("student", new Student());

        return "addStudent";
    }

    // Save Student
    @PostMapping("/students")
    public String saveStudent(@ModelAttribute Student student,
                              HttpSession session) {

        if (session.getAttribute("admin") == null) {
            return "redirect:/";
        }

        studentService.saveStudent(student);

        return "redirect:/students";
    }

    // Edit Student
    @GetMapping("/students/edit/{id}")
    public String editStudent(@PathVariable Long id,
                              Model model,
                              HttpSession session) {

        if (session.getAttribute("admin") == null) {
            return "redirect:/";
        }

        model.addAttribute("student",
                studentService.getStudentById(id));

        return "editStudent";
    }

    // Update Student
    @PostMapping("/students/{id}")
    public String updateStudent(@PathVariable Long id,
                                @ModelAttribute Student student,
                                HttpSession session) {

        if (session.getAttribute("admin") == null) {
            return "redirect:/";
        }

        Student existing = studentService.getStudentById(id);

        existing.setFirstName(student.getFirstName());
        existing.setLastName(student.getLastName());
        existing.setEmail(student.getEmail());
        existing.setMobile(student.getMobile());
        existing.setAddress(student.getAddress());

        studentService.updateStudent(existing);

        return "redirect:/students";
    }

    // Delete Student
    @GetMapping("/students/delete/{id}")
    public String deleteStudent(@PathVariable Long id,
                                HttpSession session) {

        if (session.getAttribute("admin") == null) {
            return "redirect:/";
        }

        studentService.deleteStudentById(id);

        return "redirect:/students";
    }

}