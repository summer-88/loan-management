package com.lipalater.loan.domain.group.entity;

import com.lipalater.loan.domain.common.model.BaseEntity;
import com.lipalater.loan.domain.customer.model.Customer;
import com.lipalater.loan.domain.system.model.CodeValue;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.io.Serial;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

@Getter
@Setter
@DynamicInsert
@DynamicUpdate
@Entity
@Table(name = "m_group_roles")
public class GroupRole extends BaseEntity<GroupRole> {

    @Serial
    private static final long serialVersionUID = 8655599368119967313L;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "group_id")
    private Group group;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "client_id")
    private Customer client;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "role_cv_id")
    private CodeValue role;

    public GroupRole() {
        // TODO Auto-generated constructor stub
    }

    public static GroupRole createGroupRole(final Group group, final Customer client,
        final CodeValue role) {
        return new GroupRole(group, client, role);
    }

    public GroupRole(final Group group, final Customer client, final CodeValue role) {
        this.group = group;
        this.client = client;
        this.role = role;
    }


    public void updateRole(final CodeValue role) {
        this.role = role;
    }

    public void updateClient(final Customer client) {
        this.client = client;
    }

}
