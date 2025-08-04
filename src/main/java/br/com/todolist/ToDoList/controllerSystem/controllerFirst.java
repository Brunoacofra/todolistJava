package br.com.todolist.ToDoList.controllerSystem;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/")
public class controllerFirst {
    @GetMapping("/")
    public String First(){
        return "Primeira Rota";
    }
}
