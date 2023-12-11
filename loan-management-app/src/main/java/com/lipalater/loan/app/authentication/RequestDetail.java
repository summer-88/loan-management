package com.lipalater.loan.app.authentication;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class RequestDetail {

  private String remoteAddr;
  private String servletPath;
}
