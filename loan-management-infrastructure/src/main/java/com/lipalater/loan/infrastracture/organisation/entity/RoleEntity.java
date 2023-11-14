package com.lipalater.loan.infrastracture.organisation.entity;

import com.lipalater.loan.domain.common.enums.CommonStatus;
import com.lipalater.loan.infrastracture.common.entity.BaseEntity;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

import java.io.Serial;

@Getter
@Setter
@ToString
@DynamicInsert
@DynamicUpdate
@Entity
@Table(name = "org_role")
public class RoleEntity extends BaseEntity {
    @Serial
    private static final long serialVersionUID = 4452414197148965634L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Integer id;

    @Size(max = 255)
    @NotNull
    @Column(name = "name")
    private String name;

    @Size(max = 255)
    @Column(name = "description")
    private String description;

    @Column(name = "sort")
    private Integer sort;

    @NotNull
    @Column(name = "status", nullable = false, length = 32)
    @Enumerated(EnumType.STRING)
    private CommonStatus status;
}