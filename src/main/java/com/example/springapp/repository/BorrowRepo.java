package com.example.springapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.springapp.model.Borrow;

@Repository
public interface BorrowRepo extends JpaRepository<Borrow,Long>{

}
