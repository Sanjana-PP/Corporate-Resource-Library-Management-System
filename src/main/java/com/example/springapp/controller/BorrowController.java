package com.example.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.springapp.model.Borrow;
import com.example.springapp.service.BorrowService;

@RestController
@RequestMapping("/api/borrow")
public class BorrowController {

    @Autowired
    private BorrowService service;

    @PutMapping("/{id}")
    public String updateBorrow(@PathVariable("id") long id, @RequestBody Borrow updated)
    {
        return service.updateBorrow(id,updated);
    }

    
    @GetMapping
    public ResponseEntity<List<Borrow>> getBorrow() {
        return ResponseEntity.ok(service.getBorrow());
    }
}
