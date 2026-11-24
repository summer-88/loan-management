package com.lipalater.loan.migration.callback;

import com.lipalater.loan.domain.loan.model.Fund;
import com.lipalater.loan.infrastructure.loan.repository.FundJpaRepository;
import com.lipalater.loan.migration.callback.core.Callback;
import com.lipalater.loan.migration.callback.core.DtoCallback;
import com.lipalater.loan.migration.dto.FundsDTO;
import com.lipalater.loan.migration.util.FastjsonUtil;
import java.util.List;
import java.util.stream.Collectors;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@DtoCallback(entity = "funds")
@Slf4j
public class FundsCallback implements Callback<FundsDTO> {

  @Resource
  private FundJpaRepository fundJpaRepository;

  @Transactional(rollbackFor = Exception.class)
  @Override
  public void process(List<FundsDTO> data) {
    log.warn("===>接收数据: {}", FastjsonUtil.bean2json(data));
    fundJpaRepository.saveAll(data.stream().map(dto -> {
      Fund fund = new Fund();
      fund.setId((long) dto.getId());
      fund.setName(dto.getName());
      return fund;
    }).collect(Collectors.toList()));
  }
}
