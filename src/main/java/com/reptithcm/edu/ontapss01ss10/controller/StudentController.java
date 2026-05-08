package com.reptithcm.edu.ontapss01ss10.controller;

import com.reptithcm.edu.ontapss01ss10.dto.Student;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.support.SessionStatus;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/students")
@SessionAttributes("student")
public class StudentController {

    // khoi tao session lan dau
    @ModelAttribute("student")
    public Student setStudent(){
        return new Student();
    }

    private static final List<Student> students = new ArrayList<>();
    static {
        students.add(new Student("id_101", "student name", 20));
    }

    @GetMapping
    public String getStudent(Model model, SessionStatus sessionStatus){
        model.addAttribute("students", students);
        System.out.println(students);
        return "student-list";
    }

    // === CREATE STUDENT ===
    @GetMapping("/form-add")
    public String getFormAdd(@ModelAttribute("student") Student student){
        return "form-add";
    }

    @PostMapping("/add")
    public String createStudent(@Valid @ModelAttribute("student") Student student,
                                BindingResult result,
                                SessionStatus sessionStatus){
        if(result.hasErrors()){
            return "form-add";
        }
        students.add(student);
        sessionStatus.setComplete();

        return "redirect:/students";
    }

    // === EDIT STUDENT ===
    @GetMapping("/form-edit/{id}")
    public String getFormEdit(Model model,
                              @PathVariable("id") String studentId
    ){
        Student student = students.stream().filter(s -> s.getId().equals(studentId)).findFirst().orElseThrow(() -> new RuntimeException("khong tim thay sinh vien"));
        model.addAttribute("student", student);
        return "form-edit";
    }

    @PostMapping("/edit/{id}")
    public String updateStudent(
            @PathVariable("id") String studentId
            , @Valid @ModelAttribute("student") Student student, BindingResult bindingResult,
            SessionStatus sessionStatus){
        if(bindingResult.hasErrors()){
            return "form-edit";
        }
        Student student1 = students.stream().filter(s -> s.getId().equals(studentId)).findFirst().orElseThrow(() -> new RuntimeException("khong tim thay sinh vien"));
        student1.setAge(student.getAge());
        student1.setName(student.getName());
        sessionStatus.setComplete();
        return "redirect:/students";
    }

    // === DELETE STUDENT ===
    @GetMapping("/delete/{id}")
    public String deleteStudent(@PathVariable("id") String studentId){
        students.removeIf(s -> s.getId().equals(studentId));
        return "redirect:/students";
    }
}
