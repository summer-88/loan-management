package com.lipalater.loan.infrastracture.organisation.entity;

import com.lipalater.loan.infrastracture.common.entity.BaseEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.io.Serial;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

@Getter
@Setter
@DynamicInsert
@DynamicUpdate
@Entity
@Table(name = "org_user_role")
public class UserRoleEntity extends BaseEntity {

  @Serial
  private static final long serialVersionUID = -5485323989410023220L;

  @ManyToOne
  @JoinColumn(name = "user_id")
  @ToString.Exclude
  private UserEntity user;

  @ManyToOne
  @JoinColumn(name = "role_id")
  @ToString.Exclude
  private RoleEntity role;
}
