package com.yibao.service;

import com.yibao.entity.*;
import com.yibao.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class SearchService {
    
    @Autowired
    private ConsumableRepository consumableRepository;
    
    @Autowired
    private ChineseMedicineRepository chineseMedicineRepository;
    
    @Autowired
    private WesternMedicineRepository westernMedicineRepository;
    
    @Autowired
    private PolicyRepository policyRepository;
    
    @Autowired
    private CaseRepository caseRepository;
    
    @Autowired
    private ServiceRepository serviceRepository;
    
    public Map<String, Object> search(String keyword) {
        Map<String, Object> result = new HashMap<>();
        
        if (keyword == null || keyword.trim().isEmpty()) {
            result.put("consumables", new ArrayList<>());
            result.put("chineseMedicines", new ArrayList<>());
            result.put("westernMedicines", new ArrayList<>());
            result.put("policies", new ArrayList<>());
            result.put("cases", new ArrayList<>());
            result.put("services", new ArrayList<>());
            return result;
        }
        
        result.put("consumables", consumableRepository.searchByKeyword(keyword));
        result.put("chineseMedicines", chineseMedicineRepository.searchByKeyword(keyword));
        result.put("westernMedicines", westernMedicineRepository.searchByKeyword(keyword));
        result.put("policies", policyRepository.searchByKeyword(keyword));
        result.put("cases", caseRepository.searchByKeyword(keyword));
        result.put("services", serviceRepository.searchByKeyword(keyword));
        
        return result;
    }
}
