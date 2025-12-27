
package com.examly.springapp.service;

import com.examly.springapp.model.Borrow;
import com.examly.springapp.repository.BorrowRepo;
import com.examly.springapp.service.BorrowService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BorrowServiceImpl implements BorrowService {

    private final BorrowRepo borrowRepo;

    public BorrowServiceImpl(BorrowRepo borrowRepo) {
        this.borrowRepo = borrowRepo;
    }

    @Override
    public Borrow addBorrow(Borrow borrow) {
        return borrowRepo.save(borrow);
    }

    @Override
    public List<Borrow> getAllBorrows() {
        return borrowRepo.findAll();
    }

    @Override
    public Borrow getBorrowById(Long id) {
        return borrowRepo.findById(id).orElse(null);
    }

    @Override
    public Borrow updateBorrow(Long id, Borrow borrow) {
        borrow.setBorrowId(id);
        return borrowRepo.save(borrow);
    }

    @Override
    public void deleteBorrow(Long id) {
        borrowRepo.deleteById(id);
    }
}
