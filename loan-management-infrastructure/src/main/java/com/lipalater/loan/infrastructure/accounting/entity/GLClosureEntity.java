package com.lipalater.loan.infrastructure.accounting.entity;

import com.lipalater.loan.infrastructure.common.entity.AuditableEntity;
import com.lipalater.loan.infrastructure.organisation.entity.OfficeEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import jakarta.validation.constraints.NotNull;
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
@Table(name = "acc_general_ledger_closure", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"office_id",
        "closing_date"}, name = "office_id_closing_date")})
public class GLClosureEntity extends AuditableEntity {

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "office_id", nullable = false)
  @ToString.Exclude
  @NotNull
  private OfficeEntity office;

  @Column(name = "is_deleted", nullable = false)
  @NotNull
  private Boolean deleted;

  @Column(name = "closing_date", nullable = false)
  @NotNull
  private LocalDate closingDate;

  @Column(name = "comments", length = 512)
  private String comments;
}
