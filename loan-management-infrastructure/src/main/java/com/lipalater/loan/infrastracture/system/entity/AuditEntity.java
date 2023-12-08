package com.lipalater.loan.infrastracture.system.entity;

import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.system.CommandProcessingResultType;
import com.lipalater.loan.infrastracture.common.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
import java.io.Serial;
import java.time.Instant;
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
@Table(name = "sys_audit")
public class AuditEntity extends BaseEntity {


  @Serial
  private static final long serialVersionUID = -5529545282940124557L;

  @Column(name = "global_unique_no")
  private String globalUniqueNo;

  @Enumerated(EnumType.STRING)
  @Column(name = "action_name")
  private ActionName actionName;

  @Enumerated(EnumType.STRING)
  @Column(name = "entity_name")
  private EntityName entityName;

  @Column(name = "resource_id")
  private Integer resourceId;

  @Column(name = "command_as_json")
  private String commandAsJson;

  @Enumerated(EnumType.STRING)
  @Column(name = "processing_result")
  private CommandProcessingResultType processingResult;

  @Column(name = "maker_ip")
  private String makerIp;

  @Column(name = "maker_id")
  private Integer makerId;

  @Column(name = "made_on")
  private Instant madeOn;

  @Column(name = "response_at")
  private Instant responseAt;

  @Column(name = "url")
  private String url;

  @Column(name = "customer_id")
  private Integer customerId;

  @Column(name = "loan_id")
  private Integer loanId;

  @Column(name = "office_id")
  private Integer officeId;

  @Column(name = "origin_channel")
  private String originChannel;

}
