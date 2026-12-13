package com.pm.miniwaf.Controllers;

import com.pm.miniwaf.Domain.DemoUser;
import com.pm.miniwaf.Services.userSearchService;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;

@Controller
public class DemoController {

    private final userSearchService userSearchService;

    public DemoController(userSearchService userSearchService) {
        this.userSearchService = userSearchService;
    }

    @GetMapping("/demo")
    public String helloWorld(
            @RequestParam(required = false) String name,
            Model model) {
        model.addAttribute("name", name != null ? name : "World");
        return "hello";
    }
    @GetMapping("/demo/sql")
    @ResponseBody
    public List<DemoUser> search(
            @RequestParam("name") String name) {

        return userSearchService.findUserByName(name);
    }


    @GetMapping("/demo/file")
    @ResponseBody
    public Resource findFile(@RequestParam String name){
        return new ClassPathResource("files-to-share/" + name);
    }
}