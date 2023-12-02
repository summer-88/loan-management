package com.lipalater.loan.infrastracture.common.entity;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import jakarta.persistence.PostLoad;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Transient;
import java.io.Serial;
import java.io.Serializable;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.domain.Persistable;

@MappedSuperclass
@Getter
@Setter
@NoArgsConstructor
public class AbstractPerishableCustom implements Persistable<Long>, Serializable {

  @Serial
  private static final long serialVersionUID = 5576082391448453087L;

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Getter(onMethod = @__(@Override))
  private Long id;

  @Transient
  @Setter(value = AccessLevel.NONE)
  @Getter(onMethod = @__(@Override))
  private boolean isNew = true;

  @PrePersist
  @PostLoad
  void markNotNew() {
    this.isNew = false;
  }

}
