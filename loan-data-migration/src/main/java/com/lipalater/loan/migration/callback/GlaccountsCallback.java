package com.lipalater.loan.migration.callback;

import com.lipalater.loan.domain.accounting.model.GLAccount;
import com.lipalater.loan.dto.accounting.enums.GLAccountType;
import com.lipalater.loan.dto.accounting.enums.GLAccountUsage;
import com.lipalater.loan.infrastructure.accounting.repository.GLAccountJpaRepository;
import com.lipalater.loan.migration.callback.core.Callback;
import com.lipalater.loan.migration.callback.core.DtoCallback;
import com.lipalater.loan.migration.dto.GlaccountsDTO;
import com.lipalater.loan.migration.util.FastjsonUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.time.Instant;
import java.util.List;
import java.util.stream.Collectors;

@Component
@DtoCallback(entity = "glaccounts")
public class GlaccountsCallback implements Callback<GlaccountsDTO> {

    private final Logger logger = LoggerFactory.getLogger(GlaccountsCallback.class);

    @Resource
    private GLAccountJpaRepository glAccountJpaRepository;

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void process(List<GlaccountsDTO> data) {
        logger.warn("===>接收数据: {}", FastjsonUtil.bean2json(data));

        glAccountJpaRepository.saveAll(data.stream().map(dto -> {
            GLAccount glAccount = new GLAccount();
            glAccount.setId(( long ) dto.getId());
            glAccount.setName(dto.getName());
            glAccount.setNameDecorated(dto.getNameDecorated());
            glAccount.setTagId(( long ) dto.getType().getId());
            glAccount.setGlCode(dto.getGlCode());
            glAccount.setUsage(GLAccountUsage.fromInt(dto.getUsage().getId()));
            glAccount.setManualEntriesAllowed(dto.isManualEntriesAllowed());
            glAccount.setReconciliationEnabled(dto.isReconciliationEnabled());
            glAccount.setType(GLAccountType.fromInt(dto.getType().getId()));
            glAccount.setDisabled(dto.isDisabled());

            glAccount.setUpdatedAt(Instant.now());
            glAccount.setCreatedAt(Instant.now());
            glAccount.setCreatedBy(1L);
            glAccount.setUpdatedBy(1L);
            return glAccount;
        }).collect(Collectors.toList()));
    }
}
