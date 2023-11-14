package com.lipalater.loan.infrastracture.organisation.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

@Getter
@Setter
@ToString
@DynamicInsert
@DynamicUpdate
@Entity
@Table(name = "org_permission")
public class PermissionEntity {
    @Id
    @Column(name = "id")
    private Integer id;

    @Column(name = "grouping")
    private String grouping;

    @Column(name = "code")
    private String code;

    @Column(name = "entity_name")
    private String entityName;

    @Column(name = "action_name")
    private String actionName;

    @Column(name = "selected")
    private Boolean selected;
}
