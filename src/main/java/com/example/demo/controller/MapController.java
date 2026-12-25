package com.example.demo.controller;

import com.example.demo.repository.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/map")
public class MapController {
    private final MapRepository mapRepository;
    private final TopographyRepository topographyRepository;
    private final RoadRepository roadRepository;
    private final BuildingRepository buildingRepository;
    private final IconRepository iconRepository;

    public MapController(MapRepository mapRepository, TopographyRepository topographyRepository, RoadRepository roadRepository, BuildingRepository buildingRepository, IconRepository iconRepository) {
        this.mapRepository = mapRepository;
        this.topographyRepository = topographyRepository;
        this.roadRepository = roadRepository;
        this.buildingRepository = buildingRepository;
        this.iconRepository = iconRepository;
    }

    @GetMapping("/myMap")
    public String home(Model model) {
        //TODO:id,map_id,userを入れる
        Long id=1L;
        Long userId=1L;
        Long mapId=1L;

        return "map/myMap";
    }
}
