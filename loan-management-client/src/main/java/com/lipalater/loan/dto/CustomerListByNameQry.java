package com.lipalater.loan.dto;

import com.lipalater.loan.dto.shared.Query;
import lombok.Data;

@Data
public class CustomerListByNameQry extends Query {
   private String name;

   @Override
   public void getExecutor() {

   }
}
