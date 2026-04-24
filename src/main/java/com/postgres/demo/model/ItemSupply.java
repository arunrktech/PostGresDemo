package com.postgres.demo.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "\"ITEM_SUPPLY\"", schema = "my_iv_db")
public class ItemSupply {

    @Id
    @Column(name = "\"INV_SUPPLY_ID\"")
    private String invSupplyId;

    @Column(name = "\"INV_ITEM_ID\"")
    private String invItemId;

    @Column(name = "\"ORG_ID\"")
    private String orgId;

    @Column(name = "\"UOM\"")
    private String uom;

    @Column(name = "\"Quantity\"")
    private BigDecimal quantity;

    @Column(name = "\"Active\"")
    private Boolean active;

    @Column(name = "\"PRODUCT_CATEGORY\"")
    private String productCategory;

    @Column(name = "\"NODE_ID\"")
    private String nodeId;

    @Column(name = "\"Transaction_ID\"")
    private String transactionId;

    @Column(name = "\"CREATE_TIME\"")
    private LocalDateTime createTime;

    @Column(name = "\"MODIFY_TIME\"")
    private LocalDateTime modifyTime;

    @Column(name = "\"CREATE_USER\"")
    private String createUser;

    @Column(name = "\"MODIFY_USER\"")
    private String modifyUser;

    // Default constructor
    public ItemSupply() {}

    public ItemSupply(String itemId, String nodeId, Double quantity) {
    }

    // Getters
    public String getInvSupplyId() { return invSupplyId; }
    public String getInvItemId() { return invItemId; }
    public String getOrgId() { return orgId; }
    public BigDecimal getQuantity() { return quantity; }
    public String getUom() { return uom; }
    public Boolean getActive() { return active; }
    public String getProductCategory() { return productCategory; }
    public String getNodeId() { return nodeId; }
    public String getTransactionId() { return transactionId; }
    public LocalDateTime getCreateTime() { return createTime; }
    public LocalDateTime getModifyTime() { return modifyTime; }
    public String getCreateUser() { return createUser; }
    public String getModifyUser() { return modifyUser; }

    // Setters
    public void setInvSupplyId(String invSupplyId) { this.invSupplyId = invSupplyId; }
    public void setInvItemId(String invItemId) { this.invItemId = invItemId; }
    public void setOrgId(String orgId) { this.orgId = orgId; }
    public void setQuantity(BigDecimal quantity) { this.quantity = quantity; }
    public void setUom(String uom) { this.uom = uom; }
    public void setActive(Boolean active) { this.active = active; }
    public void setProductCategory(String productCategory) { this.productCategory = productCategory; }
    public void setNodeId(String nodeId) { this.nodeId = nodeId; }
    public void setTransactionId(String transactionId) { this.transactionId = transactionId; }
    public void setCreateTime(LocalDateTime createTime) { this.createTime = createTime; }
    public void setModifyTime(LocalDateTime modifyTime) { this.modifyTime = modifyTime; }
    public void setCreateUser(String createUser) { this.createUser = createUser; }
    public void setModifyUser(String modifyUser) { this.modifyUser = modifyUser; }
}