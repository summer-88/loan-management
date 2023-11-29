package com.lipalater.loan.infrastracture.organisation.entity;

import com.lipalater.loan.infrastracture.common.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.io.Serial;
import java.time.LocalDate;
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
@Table(name = "org_office")
public class OfficeEntity extends BaseEntity {

  @Serial
  private static final long serialVersionUID = -3529908063928558125L;

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "id", nullable = false)
  private Integer id;

  @Size(max = 255)
  @NotBlank
  @Column(name = "name", nullable = false)
  private String name;

  @Size(max = 255)
  @Column(name = "name_decorated")
  private String nameDecorated;

  @NotNull
  @Column(name = "opening_date", nullable = false)
  private LocalDate openingDate;

  @Column(name = "hierarchy")
  private Integer hierarchy;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "parent_id")
  @ToString.Exclude
  private OfficeEntity parent;
}