package com.example.demo.controller;

import com.example.demo.model.entity.MapEntity;
import com.example.demo.repository.MapRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class HomeController {
    private final MapRepository mapRepository;

    public HomeController(MapRepository mapRepository) {
        this.mapRepository = mapRepository;
    }

    //index
    @GetMapping("/")
    public String home(Model model) {
        //TODO:userを入れる
        return "home/index";
    }

    @GetMapping("/home/search")
    public String search(Model model) {
        //TODO:userを入れる
        Long userId=1L;
        List<MapEntity> mapEntities = this.mapRepository.getAll(userId);
        model.addAttribute("mapEntities",mapEntities);
        return "home/search";
    }

}

