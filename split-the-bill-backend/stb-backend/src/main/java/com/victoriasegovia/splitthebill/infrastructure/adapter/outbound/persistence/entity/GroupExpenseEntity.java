package com.victoriasegovia.splitthebill.infrastructure.adapter.outbound.persistence.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "expenses")
public class GroupExpenseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "group_id", nullable = false)
    private Long groupId;

    @Column(nullable = false)
    private String title;

    @Column(name = "total_amount", nullable = false)
    private double totalAmount;

    @Column(name = "payer_id", nullable = false)
    private Long payerId;

    protected GroupExpenseEntity() {}

    public GroupExpenseEntity(Long id, Long groupId, String title, Long payerId, double totalAmount) {
        this.id = id;
        this.groupId = groupId;
        this.title = title;
        this.payerId = payerId;
        this.totalAmount = totalAmount;
    }

    public Long getId() {
        return id;
    }

    public Long getGroupId() {
        return groupId;
    }

    public String getTitle() {
        return title;
    }

    public Long getPayerId() {
        return payerId;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

}
