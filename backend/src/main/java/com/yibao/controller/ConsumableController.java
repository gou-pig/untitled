package com.yibao.controller;

import com.yibao.entity.Consumable;
import com.yibao.service.ConsumableService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/admin/consumable")
@Api(tags = "耗材管理")
@CrossOrigin(origins = "*")
public class ConsumableController {
    
    @Autowired
    private ConsumableService consumableService;
    
    @GetMapping
    @ApiOperation("获取所有耗材")
    public List<Consumable> getAllConsumables() {
        return consumableService.getAllConsumables();
    }
    
    @GetMapping("/{id}")
    @ApiOperation("根据ID获取耗材")
    public Consumable getConsumableById(@PathVariable Long id) {
        return consumableService.getConsumableById(id);
    }
    
    @PostMapping
    @ApiOperation("添加耗材")
    public Consumable addConsumable(@RequestBody Consumable consumable) {
        return consumableService.saveConsumable(consumable);
    }
    
    @PutMapping
    @ApiOperation("更新耗材")
    public Consumable updateConsumable(@RequestBody Consumable consumable) {
        return consumableService.saveConsumable(consumable);
    }
    
    @DeleteMapping("/{id}")
    @ApiOperation("删除耗材")
    public void deleteConsumable(@PathVariable Long id) {
        consumableService.deleteConsumable(id);
    }
}
