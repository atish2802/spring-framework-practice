package springmvc.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeControler {

    // Root URL "/"
    @GetMapping("/")
    public String defaultHome() {
        System.out.println("Root URL accessed");
        return "index";
    }

    // "/home" URL
    @GetMapping("/home")
    public String home() {
        System.out.println("This is Home URL");
        return "index";
    }
}
