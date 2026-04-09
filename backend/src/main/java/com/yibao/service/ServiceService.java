package com.yibao.service;

import com.yibao.repository.ServiceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ServiceService {
    
    @Autowired
    private ServiceRepository serviceRepository;
    
    public List<com.yibao.entity.Service> getAllServices() {
        return serviceRepository.findAll();
    }
    
    public com.yibao.entity.Service getServiceById(Long id) {
        return serviceRepository.findById(id).orElse(null);
    }
    
    public com.yibao.entity.Service saveService(com.yibao.entity.Service service) {
        return serviceRepository.save(service);
    }
    
    public void deleteService(Long id) {
        serviceRepository.deleteById(id);
    }
}
