package com.esprit.Dependency.tpDependencyInjection.services;

import java.util.List;
import com.esprit.Dependency.tpDependencyInjection.dao.IToDoDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class ToDoService {
    @Autowired
    @Qualifier("toDoDao") // Step 6: Prefer Spring courses by name
    private IToDoDao toDo;

    public List<String> getCoursesList() {
        return toDo.getCoursesList();
    }
}