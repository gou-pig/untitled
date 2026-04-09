package com.yibao.controller;

import com.yibao.entity.ChineseMedicine;
import com.yibao.service.ChineseMedicineService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/admin/chinese-medicine")
@Api(tags = "中医药材管理")
@CrossOrigin(origins = "*")
public class ChineseMedicineController {
    
    @Autowired
    private ChineseMedicineService chineseMedicineService;
    
    @GetMapping
    @ApiOperation("获取所有中医药材")
    public List<ChineseMedicine> getAllChineseMedicines() {
        return chineseMedicineService.getAllChineseMedicines();
    }
    
    @GetMapping("/{id}")
    @ApiOperation("根据ID获取中医药材")
    public ChineseMedicine getChineseMedicineById(@PathVariable Long id) {
        return chineseMedicineService.getChineseMedicineById(id);
    }
    
    @PostMapping
    @ApiOperation("添加中医药材")
    public ChineseMedicine addChineseMedicine(@RequestBody ChineseMedicine chineseMedicine) {
        return chineseMedicineService.saveChineseMedicine(chineseMedicine);
    }
    
    @PutMapping
    @ApiOperation("更新中医药材")
    public ChineseMedicine updateChineseMedicine(@RequestBody ChineseMedicine chineseMedicine) {
        return chineseMedicineService.saveChineseMedicine(chineseMedicine);
    }
    
    @DeleteMapping("/{id}")
    @ApiOperation("删除中医药材")
    public void deleteChineseMedicine(@PathVariable Long id) {
        chineseMedicineService.deleteChineseMedicine(id);
    }
}
