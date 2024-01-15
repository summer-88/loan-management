package com.lipalater.loan.domain.accounting.model;

import com.lipalater.loan.domain.common.model.AuditableEntity;
import com.lipalater.loan.domain.organisation.model.Office;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import jakarta.validation.constraints.NotNull;
import java.io.Serial;
import java.time.LocalDate;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

@Getter
@Setter
@DynamicInsert
@DynamicUpdate
@Entity
@Table(name = "acc_general_ledger_closure", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"office_id",
        "closing_date"}, name = "office_id_closing_date")})
public class GLClosure extends AuditableEntity<GLClosure> {

  @Serial
  private static final long serialVersionUID = 3354609251309899277L;

  @NotNull
  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "office_id", nullable = false)
  private Office office;

  @NotNull
  @Column(name = "is_deleted", nullable = false)
  private Boolean deleted = false;

  @NotNull
  @Column(name = "closing_date", nullable = false)
  private LocalDate closingDate;

  @Column(name = "comments", length = 512)
  private String comments;

}
