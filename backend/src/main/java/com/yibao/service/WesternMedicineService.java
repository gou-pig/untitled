package com.yibao.service;

import com.yibao.entity.WesternMedicine;
import com.yibao.repository.WesternMedicineRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class WesternMedicineService {
    
    @Autowired
    private WesternMedicineRepository westernMedicineRepository;
    
    public List<WesternMedicine> getAllWesternMedicines() {
        return westernMedicineRepository.findAll();
    }
    
    public WesternMedicine getWesternMedicineById(Long id) {
        return westernMedicineRepository.findById(id).orElse(null);
    }
    
    public WesternMedicine saveWesternMedicine(WesternMedicine westernMedicine) {
        return westernMedicineRepository.save(westernMedicine);
    }
    
    public void deleteWesternMedicine(Long id) {
        westernMedicineRepository.deleteById(id);
    }
}
