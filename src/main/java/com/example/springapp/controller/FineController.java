package com.example.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.springapp.model.Fine;
import com.example.springapp.service.FineService;

@RestController
@RequestMapping("api/fines")
public class FineController {


    @Autowired
    private FineService service;

    @PostMapping
    public ResponseEntity<Fine> postFine(@RequestBody Fine fine) {
        return new ResponseEntity<>(service.postFine(fine), HttpStatus.CREATED);
    }


    @GetMapping
    public ResponseEntity<List<Fine>> getFine() {
        return ResponseEntity.ok(service.getFine());
    }
}
