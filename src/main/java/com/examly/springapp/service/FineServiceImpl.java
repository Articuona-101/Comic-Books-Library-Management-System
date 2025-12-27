// package com.examly.springapp.service;

// import org.springframework.stereotype.Service;

// @Service
// public class FineServiceImpl implements FineService {
// }
package com.examly.springapp.service;

import com.examly.springapp.model.Fine;
import com.examly.springapp.repository.FineRepo;
import com.examly.springapp.service.FineService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FineServiceImpl implements FineService {

    private final FineRepo fineRepo;

    public FineServiceImpl(FineRepo fineRepo) {
        this.fineRepo = fineRepo;
    }

    @Override
    public Fine addFine(Fine fine) {
        return fineRepo.save(fine);
    }

    @Override
    public List<Fine> getAllFines() {
        return fineRepo.findAll();
    }

    @Override
    public Fine getFineById(Long id) {
        return fineRepo.findById(id).orElse(null);
    }

    @Override
    public Fine updateFine(Long id, Fine fine) {
        fine.setFineId(id);
        return fineRepo.save(fine);
    }

    @Override
    public void deleteFine(Long id) {
        fineRepo.deleteById(id);
    }
}
