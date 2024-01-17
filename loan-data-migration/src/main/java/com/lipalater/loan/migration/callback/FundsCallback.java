package com.lipalater.loan.migration.callback;

import com.lipalater.loan.domain.loan.model.Fund;
import com.lipalater.loan.infrastructure.loan.repository.FundJpaRepository;
import com.lipalater.loan.migration.callback.core.Callback;
import com.lipalater.loan.migration.callback.core.DtoCallback;
import com.lipalater.loan.migration.dto.FundsDTO;
import com.lipalater.loan.migration.util.FastjsonUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;
import java.util.stream.Collectors;

@Component
@DtoCallback(entity = "funds")
public class FundsCallback implements Callback<FundsDTO> {

    private final Logger logger = LoggerFactory.getLogger(FundsCallback.class);

    @Resource
    private FundJpaRepository fundJpaRepository;

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void process(List<FundsDTO> data) {
        logger.warn("===>接收数据: {}", FastjsonUtil.bean2json(data));
        fundJpaRepository.saveAll(data.stream().map(dto -> {
            Fund fund = new Fund();
            fund.setId(( long ) dto.getId());
            fund.setName(dto.getName());
            return fund;
        }).collect(Collectors.toList()));
    }
}
