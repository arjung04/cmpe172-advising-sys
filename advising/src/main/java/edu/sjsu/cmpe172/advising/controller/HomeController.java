package edu.sjsu.cmpe172.advising.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Page Controller for the home page.
 * Each controller method maps 1-to-1 with one page/view.
 */
@Controller
public class HomeController {

    /** GET / → home.html */
    @GetMapping("/")
    public String home() {
        return "home";
    }
}
