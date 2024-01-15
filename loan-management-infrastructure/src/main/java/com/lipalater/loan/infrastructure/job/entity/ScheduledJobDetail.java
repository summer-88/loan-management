package com.lipalater.loan.infrastructure.job.entity;

import com.lipalater.loan.domain.common.model.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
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
@Table(name = "scheduled_job_detail")
public class ScheduledJobDetail extends BaseEntity<ScheduledJobDetail> {

  @Column(name = "`name`")
  private String name;
  @Column(name = "`group`")
  private String group;
  @Column(name = "`desc`")
  private String desc;
  @Column(name = "clazz")
  private String clazz;
  @Column(name = "cron")
  private String cron;
  @Column(name = "concurrent")
  private String concurrent;
  @Column(name = "method")
  private String method;
  @Column(name = "createTime")
  private Date createTime;
  @Column(name = "updateTime")
  private Date updateTime;
  @Column(name = "json_param")
  private String jsonParam;
}
