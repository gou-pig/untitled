package com.yibao.service;

import com.yibao.entity.ChineseMedicine;
import com.yibao.repository.ChineseMedicineRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ChineseMedicineService {
    
    @Autowired
    private ChineseMedicineRepository chineseMedicineRepository;
    
    public List<ChineseMedicine> getAllChineseMedicines() {
        return chineseMedicineRepository.findAll();
    }
    
    public ChineseMedicine getChineseMedicineById(Long id) {
        return chineseMedicineRepository.findById(id).orElse(null);
    }
    
    public ChineseMedicine saveChineseMedicine(ChineseMedicine chineseMedicine) {
        return chineseMedicineRepository.save(chineseMedicine);
    }
    
    public void deleteChineseMedicine(Long id) {
        chineseMedicineRepository.deleteById(id);
    }
}
