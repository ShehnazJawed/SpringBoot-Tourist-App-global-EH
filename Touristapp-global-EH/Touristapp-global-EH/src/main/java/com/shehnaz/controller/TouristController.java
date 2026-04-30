package com.shehnaz.controller;

import com.shehnaz.entity.Tourist;
import com.shehnaz.iservice.ITouristService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tourist")
public class TouristController {

    @Autowired
    private ITouristService iTouristService;

    @PostMapping("/register")
    public ResponseEntity<String> registerTourist(@RequestBody Tourist tourist){
        String response=iTouristService.addTourist(tourist);
        return new ResponseEntity<String>(response, HttpStatus.CREATED);
    }

    @PatchMapping("/updateBudget/{id}/{budget}")
    public ResponseEntity<String> updateTouristBudget(@PathVariable("id") Integer id, @PathVariable("budget") double budget){

            String response = iTouristService.updateTourist(id, budget);
            return new ResponseEntity<String>(response, HttpStatus.OK);

    }
    @PutMapping("/updateTourist")
    public ResponseEntity<String> updateTouristInfo(@RequestBody Tourist tourist){

            String response = iTouristService.updateTourist(tourist);
            return new ResponseEntity<String>(response, HttpStatus.OK);

    }

    @DeleteMapping("/deleteTourist/{id}")
    public ResponseEntity<String> deleteTourist(@PathVariable("id") Integer id){

            String response = iTouristService.deleteTourist(id);
            return new ResponseEntity<String>(response, HttpStatus.OK);

    }

    @GetMapping("/getTourist/{id}")
    public ResponseEntity<?> getTourist(@PathVariable("id") Integer id){

            Tourist tourist= iTouristService.getTourist(id);
            return new ResponseEntity<Tourist>(tourist, HttpStatus.OK);

    }
    @GetMapping("/getAllTourist")
    public ResponseEntity<?> getAllTourists(){

//            List<Tourist> tourist= iTouristService.getAllTourists();
            return new ResponseEntity<>(iTouristService.getAllTourists(), HttpStatus.OK);

    }

}
