package com.lipalater.loan.migration.callback;

import com.lipalater.loan.domain.organisation.model.Office;
import com.lipalater.loan.infrastructure.organisation.repository.OfficeJpaRepository;
import com.lipalater.loan.migration.callback.core.Callback;
import com.lipalater.loan.migration.callback.core.DtoCallback;
import com.lipalater.loan.migration.dto.OfficeDTO;
import com.lipalater.loan.migration.retrofit.RetrofitService;
import com.lipalater.loan.migration.util.FastjsonUtil;
import com.lipalater.loan.migration.util.StringUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.time.Instant;
import java.util.List;
import java.util.Objects;

@Component
@DtoCallback(entity = "office")
public class OfficeCallback implements Callback<OfficeDTO> {

    private final Logger logger = LoggerFactory.getLogger(OfficeCallback.class);

    @Resource
    private RetrofitService retrofitService;

    @Resource
    private OfficeJpaRepository officeJpaRepository;

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void process(List<OfficeDTO> data) {
        logger.warn("===>接收数据: {}", FastjsonUtil.bean2json(data));

        for (OfficeDTO datum : data) {
            String json = retrofitService.queryOfficeDetail(datum.getId());
            OfficeDTO dto = FastjsonUtil.json2bean(json, OfficeDTO.class);

            Office office = new Office();
            office.setId(( long ) dto.getId());
            office.setName(dto.getName());
            office.setNameDecorated(dto.getNameDecorated());
            office.setOpeningDate(StringUtil.list2localdate(dto.getOpeningDate()));

            if (Objects.nonNull(dto.getParentId())) {
                Office parent = new Office();
                parent.setId(( long ) dto.getParentId());
                parent.setName(dto.getParentName());
                office.setParent(parent);
            }

            office.setUpdatedAt(Instant.now());
            office.setCreatedAt(Instant.now());
            office.setCreatedBy(1L);
            office.setUpdatedBy(1L);

            officeJpaRepository.save(office);
        }
    }
}
