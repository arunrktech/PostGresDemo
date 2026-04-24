package com.postgres.demo.service;

import com.postgres.demo.model.ItemSupply;
import com.postgres.demo.repository.ItemSupplyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.stream.Collectors;
import java.util.List;

@Service
public class ItemSupplyServiceImpl implements ItemSupplyService {

    @Autowired
    ItemSupplyRepository itemSupplyRepository;


    @Override
    public List<ItemSupply> getSupplyByItemId(String itemId) {
        return itemSupplyRepository.findByInvItemId(itemId).stream()
                .filter(supply -> Boolean.TRUE.equals(supply.getActive()))
                .collect(Collectors.toList());
    }

    @Override
    public List<ItemSupply> getSupplyByNodeAndItem(String nodeId, String itemId) {
        return itemSupplyRepository.findByNodeIdAndInvItemId(nodeId,itemId);
    }
    @Override
    public ItemSupply getAvailableQty(String nodeId, String itemId) {

        Double quantity = itemSupplyRepository.findByNodeIdAndInvItemId(nodeId,itemId).stream().mapToDouble(itemSupply -> itemSupply.getQuantity().doubleValue()).sum();
        return new ItemSupply(itemId,nodeId,quantity);
    }


}
