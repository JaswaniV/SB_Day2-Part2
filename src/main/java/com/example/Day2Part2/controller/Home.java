package com.example.Day2Part2.controller;

import com.example.Day2Part2.model.StudentModel;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;

@RestController
public class Home {
    ArrayList<StudentModel> ans = new ArrayList<>();
    @GetMapping("/")
    public ArrayList<StudentModel> getStudent(){
        StudentModel student1 = new StudentModel(1,"Vishal","vj@email.com");
        ans.add(student1);
        StudentModel student2 = new StudentModel(2,"Yogesh","yj@email.com");
        ans.add(student2);
        StudentModel student3 = new StudentModel(3,"Bhavana","bj@email.com");
        ans.add(student3);
        StudentModel student4 = new StudentModel(4,"Sumit","sj@email.com");
        ans.add(student4);
        StudentModel student5 = new StudentModel(5,"Raja","rj@email.com");
        ans.add(student5);
        return ans;
    }
}
