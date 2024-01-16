package com.lipalater.loan.dto.organization.office.data;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class OfficeData implements Serializable {

  @Serial
  private static final long serialVersionUID = 4830546228532345668L;

  private Long id;

  private String name;

  private String nameDecorated;

  private LocalDate openingDate;

  private Integer hierarchy;

  private Long parentId;

  private String parentName;
}
