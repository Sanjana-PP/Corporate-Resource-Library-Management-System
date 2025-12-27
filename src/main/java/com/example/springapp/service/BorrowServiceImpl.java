package com.example.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.springapp.model.Borrow;
import com.example.springapp.repository.BorrowRepo;

@Service
public class BorrowServiceImpl implements BorrowService{

    @Autowired
    private BorrowRepo repo;

    public String updateBorrow( long borrowId, Borrow updated)
    {
        Borrow existing =repo.findById(borrowId).orElse(null);
        if(existing==null)
        {
        return "No records found with the id you have provided";
        }
        existing.setBook(updated.getBook());
        existing.setEmployee(updated.getEmployee());
        existing.setBorrowDate(updated.getBorrowDate());
        existing.setReturnDate(updated.getReturnDate());

        repo.save(existing);
        return "Student Record updated successfully";
    }

    @Override
    public List<Borrow> getBorrow() {
        return repo.findAll();
    }
}
