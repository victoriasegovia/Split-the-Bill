package com.victoriasegovia.splitthebill.infrastructure.adapter.outbound.persistence.entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OrderBy;
import jakarta.persistence.Table;

@Entity
@Table(name = "group_app")
public class GroupEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "group_id", insertable = false, updatable = false)
    @OrderBy("id")
    private List<GroupMemberEntity> members = new ArrayList<>();

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    @JoinColumn(name = "group_id", insertable = false, updatable = false)
    @OrderBy("id")
    private List<GroupExpenseEntity> expenses = new ArrayList<>();

    protected GroupEntity() {}

    public GroupEntity(Long id, String name, List<GroupMemberEntity> members, List<GroupExpenseEntity> expenses) {
        this.id = id;
        this.name = name;
        this.members = members;
        this.expenses = expenses;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public List<GroupMemberEntity> getMembers() {
        return members;
    }

    public List<GroupExpenseEntity> getExpenses() {
        return expenses;
    }

}
