package com.example.springapp.service;

import java.util.List;

import com.example.springapp.model.Fine;

public interface FineService {

    Fine postFine(Fine fine);

    List<Fine> getFine();

}
