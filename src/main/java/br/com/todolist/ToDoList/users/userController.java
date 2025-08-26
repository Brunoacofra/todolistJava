package br.com.todolist.ToDoList.users;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/users")
public class userController {
    @PostMapping("/")
    public void create(@RequestBody userModal userModal){
        System.out.println(userModal.username);
    }
}
