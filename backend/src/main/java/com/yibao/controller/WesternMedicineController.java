package com.yibao.controller;

import com.yibao.entity.WesternMedicine;
import com.yibao.service.WesternMedicineService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/admin/western-medicine")
@Api(tags = "西药药材管理")
@CrossOrigin(origins = "*")
public class WesternMedicineController {
    
    @Autowired
    private WesternMedicineService westernMedicineService;
    
    @GetMapping
    @ApiOperation("获取所有西药药材")
    public List<WesternMedicine> getAllWesternMedicines() {
        return westernMedicineService.getAllWesternMedicines();
    }
    
    @GetMapping("/{id}")
    @ApiOperation("根据ID获取西药药材")
    public WesternMedicine getWesternMedicineById(@PathVariable Long id) {
        return westernMedicineService.getWesternMedicineById(id);
    }
    
    @PostMapping
    @ApiOperation("添加西药药材")
    public WesternMedicine addWesternMedicine(@RequestBody WesternMedicine westernMedicine) {
        return westernMedicineService.saveWesternMedicine(westernMedicine);
    }
    
    @PutMapping
    @ApiOperation("更新西药药材")
    public WesternMedicine updateWesternMedicine(@RequestBody WesternMedicine westernMedicine) {
        return westernMedicineService.saveWesternMedicine(westernMedicine);
    }
    
    @DeleteMapping("/{id}")
    @ApiOperation("删除西药药材")
    public void deleteWesternMedicine(@PathVariable Long id) {
        westernMedicineService.deleteWesternMedicine(id);
    }
}
