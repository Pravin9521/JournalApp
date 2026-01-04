package com.application1.application1.Controller;

import com.application1.application1.Entity.User;
import com.application1.application1.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/public")
public class PublicController {
    @Autowired
    private UserService userService;

    @GetMapping("/health-check")
    public String healthcheck(){
        return "ok";
    }

    @PostMapping("/create_user")
    public void createUser(@RequestBody User user){
        userService.saveNewUser(user);
    }

}
