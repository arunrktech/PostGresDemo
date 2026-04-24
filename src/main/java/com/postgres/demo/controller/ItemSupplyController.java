package com.postgres.demo.controller;

import com.postgres.demo.model.ItemSupply;
import com.postgres.demo.service.ItemSupplyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/supply")
public class ItemSupplyController {

    @Autowired
    private ItemSupplyService itemSupplyService;

    @GetMapping("/item/{itemId}")
    public ResponseEntity<List<ItemSupply>> getSupplyById(@PathVariable String itemId){
        System.out.println(itemId);
        return ResponseEntity.ok(itemSupplyService.getSupplyByItemId(itemId));
    }
}
