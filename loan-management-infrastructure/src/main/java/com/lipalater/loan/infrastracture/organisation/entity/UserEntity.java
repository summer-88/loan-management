package com.lipalater.loan.infrastracture.organisation.entity;

import com.lipalater.loan.domain.organisation.enums.UserStatus;
import com.lipalater.loan.infrastracture.common.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.io.Serial;
import java.util.List;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@Entity
@Table(name = "org_user")
public class UserEntity extends BaseEntity {
    @Serial
    private static final long serialVersionUID = -6259487041749772104L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Integer id;

    @Size(max = 255)
    @NotBlank
    @Column(name = "user_name", nullable = false)
    private String userName;

    @Size(max = 255)
    @NotBlank
    @Column(name = "first_name", nullable = false)
    private String firstName;

    @Size(max = 255)
    @NotBlank
    @Column(name = "last_name", nullable = false)
    private String lastName;

    @Size(max = 255)
    @Email
    @NotBlank
    @Column(name = "email", nullable = false)
    private String email;

    @Size(max = 255)
    @NotBlank
    @Column(name = "password", nullable = false)
    private String password;

    @Size(max = 8)
    @NotBlank
    @Column(name = "calling_code", nullable = false)
    private String callingCode;

    @Size(max = 32)
    @NotBlank
    @Column(name = "phone_number", nullable = false)
    private String phoneNumber;

    @NotNull
    @Column(name = "status", nullable = false)
    @Enumerated(EnumType.STRING)
    private UserStatus status;

    @NotNull
    @ManyToOne(fetch = FetchType.EAGER, optional = false)
    @JoinColumn(name = "office_id", nullable = false)
    @ToString.Exclude
    private OfficeEntity office;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "staff_id")
    @ToString.Exclude
    private StaffEntity staff;

    @ManyToMany
    @JoinTable(
        name = "org_user_role",
        joinColumns = @JoinColumn(name = "user_id"),
        inverseJoinColumns = @JoinColumn(name = "role_id")
    )
    @ToString.Exclude
    private List<RoleEntity> roles;
}