package com.lipalater.loan.migration.callback;

import com.lipalater.loan.domain.organisation.model.Office;
import com.lipalater.loan.domain.organisation.model.Staff;
import com.lipalater.loan.infrastructure.organisation.repository.StaffJpaRepository;
import com.lipalater.loan.migration.callback.core.Callback;
import com.lipalater.loan.migration.callback.core.DtoCallback;
import com.lipalater.loan.migration.dto.StaffDTO;
import com.lipalater.loan.migration.util.FastjsonUtil;
import com.lipalater.loan.migration.util.StringUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.time.Instant;
import java.util.List;
import java.util.stream.Collectors;

@Component
@DtoCallback(entity = "staff")
public class StaffCallback implements Callback<StaffDTO> {

    private final Logger logger = LoggerFactory.getLogger(StaffCallback.class);

    @Resource
    private StaffJpaRepository staffJpaRepository;

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void process(List<StaffDTO> data) {
        logger.warn("===>接收数据: {}", FastjsonUtil.bean2json(data));

        staffJpaRepository.saveAll(data.stream().map(dto -> {
            Staff staff = new Staff();
            staff.setId(( long ) dto.getId());
            staff.setFirstName(dto.getFirstname());
            staff.setLastName(dto.getLastname());
            staff.setIsLoanOfficer(dto.isIsLoanOfficer());
            staff.setJoiningDate(StringUtil.list2localdate(dto.getJoiningDate()));

            if (dto.getOfficeId() > 0) {
                Office office = new Office();
                office.setName(dto.getOfficeName());
                office.setId(( long ) dto.getOfficeId());
                staff.setOffice(office);
            }

            staff.setUpdatedAt(Instant.now());
            staff.setCreatedAt(Instant.now());
            staff.setCreatedBy(1L);
            staff.setUpdatedBy(1L);

            return staff;
        }).collect(Collectors.toList()));
    }
}
