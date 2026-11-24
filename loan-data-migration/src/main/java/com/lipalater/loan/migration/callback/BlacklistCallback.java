package com.lipalater.loan.migration.callback;

import com.lipalater.loan.domain.customer.model.CustomerBlacklist;
import com.lipalater.loan.infrastructure.customer.repository.CustomerBlacklistJpaRepository;
import com.lipalater.loan.migration.callback.core.Callback;
import com.lipalater.loan.migration.callback.core.DtoCallback;
import com.lipalater.loan.migration.dto.BlacklistDTO;
import com.lipalater.loan.migration.util.FastjsonUtil;
import java.time.Instant;
import java.util.List;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Component
@DtoCallback(entity = "blacklist")
@RequiredArgsConstructor
@Slf4j
public class BlacklistCallback implements Callback<BlacklistDTO> {

  private final CustomerBlacklistJpaRepository customerBlacklistJpaRepository;

  @Override
  public void process(List<BlacklistDTO> data) {
    log.warn("===>接收数据: {}", FastjsonUtil.bean2json(data));

    customerBlacklistJpaRepository.saveAll(data.stream().map(dto -> {
      CustomerBlacklist blacklist = new CustomerBlacklist();
      blacklist.setId((long) dto.getId());
      blacklist.setNote(dto.getNote());
      blacklist.setDisplayName(dto.getClientName());
      blacklist.setDocumentKey(dto.getDocumentKey());

      blacklist.setUpdatedAt(Instant.now());
      blacklist.setCreatedAt(Instant.now());
      blacklist.setCreatedBy(1L);
      blacklist.setUpdatedBy(1L);

      return blacklist;
    }).collect(Collectors.toList()));
  }
}
