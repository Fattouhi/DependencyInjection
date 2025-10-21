package com.esprit.Dependency.tpDependencyInjection.dao;

import java.util.ArrayList;
import java.util.List;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;

@Repository
@Primary // Step 5: Give preference to Spring courses
public class ToDoDao implements IToDoDao {
    public List<String> getCoursesList() {
        List<String> courses = new ArrayList<String>();
        courses.add("Maven");
        courses.add("Dependency Injection");
        courses.add("Spring Data JPA");
        courses.add("Spring AOP");
        return courses;
    }
}