package com.lipalater.loan.domain.loan.model;

import com.lipalater.loan.domain.common.model.BaseEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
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
@Table(name = "m_fund", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"name"}, name = "fund_name_org")})
public class Fund extends BaseEntity<Fund> {

  @Serial
  private static final long serialVersionUID = 3068320174673395915L;

  private String name;

}
