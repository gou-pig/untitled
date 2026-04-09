package com.yibao.service;

import com.yibao.entity.Case;
import com.yibao.repository.CaseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CaseService {
    
    @Autowired
    private CaseRepository caseRepository;
    
    public List<Case> getAllCases() {
        return caseRepository.findAll();
    }
    
    public Case getCaseById(Long id) {
        return caseRepository.findById(id).orElse(null);
    }
    
    public Case saveCase(Case caseEntity) {
        return caseRepository.save(caseEntity);
    }
    
    public void deleteCase(Long id) {
        caseRepository.deleteById(id);
    }
}
