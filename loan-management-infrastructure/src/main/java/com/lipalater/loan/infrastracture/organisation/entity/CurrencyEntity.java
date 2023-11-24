package com.lipalater.loan.infrastracture.organisation.entity;

import com.lipalater.loan.infrastracture.common.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.io.Serial;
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
@Table(name = "org_currency")
public class CurrencyEntity extends BaseEntity {

  @Serial
  private static final long serialVersionUID = 436525989753824721L;

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "id", nullable = false)
  private Integer id;

  @Size(max = 16)
  @NotBlank
  @Column(name = "code", nullable = false, length = 16)
  private String code;

  @Size(max = 32)
  @NotBlank
  @Column(name = "name", nullable = false, length = 32)
  private String name;

  @NotNull
  @Column(name = "decimal_places", nullable = false)
  private Integer decimalPlaces;

  @Size(max = 16)
  @Column(name = "display_symbol", length = 16)
  private String displaySymbol;

  @Size(max = 64)
  @NotBlank
  @Column(name = "name_code", nullable = false, length = 64)
  private String nameCode;

  @Size(max = 128)
  @NotBlank
  @Column(name = "display_label", nullable = false, length = 128)
  private String displayLabel;

  @Column(name = "selected")
  private Boolean selected;
}