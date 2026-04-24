package com.postgres.demo.repository;

import com.postgres.demo.model.ItemSupply;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ItemSupplyRepository extends JpaRepository<ItemSupply,String> {


    List<ItemSupply> findByInvItemId(String itemId);
    List<ItemSupply> findByNodeIdAndInvItemId(String nodeId, String invItemId);

}


