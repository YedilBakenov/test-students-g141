package com.test.students.controller;

import com.test.students.db.DB;
import com.test.students.entity.Student;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class StudentsController {

    @GetMapping(value = "/")
    public String mainPage(Model model){

        model.addAttribute("students", DB.studentList);
        return "index";
    }

    @PostMapping(value = "/add")
    public String addSt(Student student){

        System.out.println(student.toString());


        DB.addStudent(student);
        return "redirect:/";
    }

    @GetMapping(value = "/add")
    public String addStPage(){
        return "add-page";
    }

}
