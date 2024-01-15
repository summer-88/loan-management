package com.lipalater.loan.infrastructure.job.entity;

import com.lipalater.loan.domain.common.model.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import java.util.Date;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import lombok.experimental.Accessors;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

@Getter
@Setter
@NoArgsConstructor
@Accessors(chain = true)
@ToString
@DynamicInsert
@DynamicUpdate
@Entity
@Table(name = "scheduled_job_run_history")
public class ScheduledJobRunHistory extends BaseEntity<ScheduledJobRunHistory> {

  @Column(name = "job_id")
  private Long jonDetailId;

  @Column(name = "version")
  private Long version;

  @Column(name = "start_time")
  @Temporal(TemporalType.TIMESTAMP)
  private Date startTime;

  @Column(name = "end_time")
  @Temporal(TemporalType.TIMESTAMP)
  private Date endTime;

  @Column(name = "status")
  private String status;

  @Column(name = "error_message")
  private String errorMessage;

  @Column(name = "trigger_type")
  private String triggerType;

  @Column(name = "error_log")
  private String errorLog;
}
