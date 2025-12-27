package com.example.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.springapp.model.Fine;
import com.example.springapp.repository.FineRepo;

@Service
public class FineServiceImpl implements FineService{

    @Autowired
    private FineRepo repo;

    @Override
    public Fine postFine(Fine fine) {
        return repo.save(fine);
    }

    @Override
    public List<Fine> getFine() {
        return repo.findAll();
    }
}

