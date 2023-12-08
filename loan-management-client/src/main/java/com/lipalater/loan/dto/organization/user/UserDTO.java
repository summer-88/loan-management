package com.lipalater.loan.dto.organization.user;

import com.lipalater.loan.dto.organization.office.OfficeDTO;
import com.lipalater.loan.dto.organization.staff.StaffDTO;
import com.lipalater.loan.dto.shared.DTO;
import jakarta.validation.constraints.Size;
import java.io.Serial;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserDTO extends DTO {

  @Serial
  private static final long serialVersionUID = 21825305344997797L;

  @Size(max = 255)
  private String userName;

  @Size(max = 255)
  private String firstName;

  @Size(max = 255)
  private String lastName;

  @Size(max = 255)
  private String email;

  private String status;

  private OfficeDTO office;

  private StaffDTO staff;
}
