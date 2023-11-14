package com.lipalater.loan.infrastracture.system.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

import java.time.Instant;

@Getter
@Setter
@ToString
@DynamicInsert
@DynamicUpdate
@Entity
@Table(name = "sys_audit")
public class AuditEntity {
    @Id
    @Column(name = "id")
    private Integer id;

    @Column(name = "global_unique_no")
    private String globalUniqueNo;

    @Column(name = "action_name")
    private String actionName;

    @Column(name = "entity_name")
    private String entityName;

    @Column(name = "resource_id")
    private Integer resourceId;

    @Column(name = "command_as_json")
    private String commandAsJson;

    @Column(name = "processing_result")
    private String processingResult;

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
