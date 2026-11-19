package com.lipalater.loan.migration.controller;

import com.lipalater.loan.migration.service.BizService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api")
public class ApiCallController {

  @Resource
  private BizService bizService;

  @GetMapping("call")
  public String callAPI(@RequestParam("entity") String entity) {
    bizService.call(entity);
    return "";
  }
}
