package com.yibao.service;

import com.yibao.entity.Consumable;
import com.yibao.repository.ConsumableRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ConsumableService {
    
    @Autowired
    private ConsumableRepository consumableRepository;
    
    public List<Consumable> getAllConsumables() {
        return consumableRepository.findAll();
    }
    
    public Consumable getConsumableById(Long id) {
        return consumableRepository.findById(id).orElse(null);
    }
    
    public Consumable saveConsumable(Consumable consumable) {
        return consumableRepository.save(consumable);
    }
    
    public void deleteConsumable(Long id) {
        consumableRepository.deleteById(id);
    }
}
