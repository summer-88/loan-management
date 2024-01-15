package com.lipalater.loan.domain.common.model;

import com.lipalater.loan.domain.shared.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import java.io.Serial;
import java.io.Serializable;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@MappedSuperclass
@NoArgsConstructor
public class BaseEntity<T extends BaseEntity<T>> implements Serializable, Entity<T, Long> {

  @Serial
  private static final long serialVersionUID = 5576082391448453087L;

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;


  @Override
  public Long id() {
    return getId();
  }
}
