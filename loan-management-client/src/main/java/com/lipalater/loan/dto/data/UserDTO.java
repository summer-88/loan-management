package com.lipalater.loan.dto.data;

import jakarta.validation.constraints.Size;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.time.Instant;

@Data
public class UserDTO implements Serializable {
    @Serial
    private static final long serialVersionUID = 21825305344997797L;
    
    private Integer id;

    @Size(max = 255)
    private String userName;

    @Size(max = 255)
    private String firstName;

    @Size(max = 255)
    private String lastName;

    @Size(max = 255)
    private String email;

    @Size(max = 255)
    private String password;

    private String status;

    private Integer officeId;

    private Integer staffId;

    private Instant createdAt;

    private Instant updatedAt;

    public boolean isActivated() {
        return "active".equalsIgnoreCase(status);
    }

}
