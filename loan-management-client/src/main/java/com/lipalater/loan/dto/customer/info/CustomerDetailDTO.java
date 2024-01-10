package com.lipalater.loan.dto.customer.info;

import com.lipalater.loan.dto.customer.identification.CustomerIdentificationDTO;
import java.util.List;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CustomerDetailDTO extends CustomerDTO {

  private List<CustomerIdentificationDTO> identifiers;
}
