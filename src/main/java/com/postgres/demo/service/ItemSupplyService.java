package com.postgres.demo.service;

import com.postgres.demo.model.ItemSupply;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface ItemSupplyService {

    List<ItemSupply> getSupplyByItemId(String itemId);

    List<ItemSupply> getSupplyByNodeAndItem(String nodeId, String itemId);

     ItemSupply getAvailableQty(String nodeId, String itemId);

}
