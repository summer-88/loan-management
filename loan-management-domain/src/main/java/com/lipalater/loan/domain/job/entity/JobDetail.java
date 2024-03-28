package com.lipalater.loan.domain.job.entity;

import com.lipalater.loan.domain.common.model.BaseEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.io.Serial;
import java.time.Instant;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

/**
 * @author Tony 2024/2/7
 */

@Getter
@Setter
@DynamicInsert
@DynamicUpdate
@Entity
@Table(name = "job")
public class JobDetail extends BaseEntity<JobDetail> {

  @Serial
  private static final long serialVersionUID = -442945609472638141L;

  private String name;

  private String displayName;

  private String cronExpression;

  private LocalDateTime previousRunStartTime;

  private LocalDateTime nextRunTime;

  private Boolean active;

  private Boolean currentlyRunning;

  private Instant createTime;

}
