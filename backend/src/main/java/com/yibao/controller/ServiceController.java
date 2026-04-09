package com.yibao.controller;

import com.yibao.entity.Service;
import com.yibao.service.ServiceService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/admin/service")
@Api(tags = "服务管理")
@CrossOrigin(origins = "*")
public class ServiceController {
    
    @Autowired
    private ServiceService serviceService;
    
    @GetMapping
    @ApiOperation("获取所有服务")
    public List<Service> getAllServices() {
        return serviceService.getAllServices();
    }
    
    @GetMapping("/{id}")
    @ApiOperation("根据ID获取服务")
    public Service getServiceById(@PathVariable Long id) {
        return serviceService.getServiceById(id);
    }
    
    @PostMapping
    @ApiOperation("添加服务")
    public Service addService(@RequestBody Service service) {
        return serviceService.saveService(service);
    }
    
    @PutMapping
    @ApiOperation("更新服务")
    public Service updateService(@RequestBody Service service) {
        return serviceService.saveService(service);
    }
    
    @DeleteMapping("/{id}")
    @ApiOperation("删除服务")
    public void deleteService(@PathVariable Long id) {
        serviceService.deleteService(id);
    }
}
