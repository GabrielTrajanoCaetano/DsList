package com.gabrielbackend.dslist.controllers;

import com.gabrielbackend.dslist.dto.GameDto;
import com.gabrielbackend.dslist.dto.GameDtoRequest;
import com.gabrielbackend.dslist.dto.GameMinDto;
import com.gabrielbackend.dslist.services.GameService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "/games")
public class GameController {

    @Autowired
    public GameService gameService;

    @PostMapping(value = "/create")
    public GameDto createGame(@RequestBody GameDtoRequest request){
        return gameService.createGame(request);
    }

    @GetMapping
    public List<GameMinDto> findAll(){
        List<GameMinDto> result = gameService.findAll();
        return result;
    }
    @GetMapping("/{id}")
    public GameDto findById(@PathVariable Long id){
        return gameService.findById(id);
    }

}
