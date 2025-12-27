package com.example.springapp.service;

import java.util.List;

import com.example.springapp.model.Borrow;

public interface BorrowService {

    String updateBorrow(long borrowId,Borrow updated);
    List<Borrow> getBorrow();
}
