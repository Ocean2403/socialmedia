package com.ocean.socialmedia.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import static org.springframework.web.bind.annotation.RequestMethod.GET;

@Controller
//RestController retun text, Controller return UI
public class MainController {
    @RequestMapping("/")
    @ResponseBody
    public String home() {
        return "Hello World to Ocean Web!";
    }

    @RequestMapping(path ="/login", method = GET)
    public String login() {
        return "login";
    }
}
