package com.lipalater.loan.infrastructure.job.service;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.bean.copier.CopyOptions;
import com.lipalater.loan.infrastructure.job.entity.ScheduledJobDetail;
import com.lipalater.loan.infrastructure.job.event.ScheduledJobDeleteEvent;
import com.lipalater.loan.infrastructure.job.event.ScheduledJobSaveEvent;
import com.lipalater.loan.infrastructure.job.event.ScheduledJobUpdateEvent;
import com.lipalater.loan.infrastructure.job.event.ScheduledJobUpdateStateEvent;
import com.lipalater.loan.infrastructure.job.repository.ScheduledJobDetailJpaRepository;
import java.util.Objects;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.springframework.beans.BeansException;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ScheduledJobDetailServiceImpl implements ScheduledJobDetailService,
    ApplicationContextAware {

  private final ScheduledJobDetailJpaRepository scheduledJobDetailJpaRepository;
  private ApplicationContext applicationContext;

  @Override
  public void setApplicationContext(@NonNull ApplicationContext applicationContext)
      throws BeansException {
    this.applicationContext = applicationContext;
  }

  @Override
  public boolean exist(String name, String group) {
    return scheduledJobDetailJpaRepository.existsByNameAndGroup(name, group);
  }

  @Override
  public ScheduledJobDetail getById(long id) {
    return scheduledJobDetailJpaRepository.findById(id).orElse(null);
  }

  @Override
  public ScheduledJobDetail save(ScheduledJobDetail scheduledJobDetail) {
    ScheduledJobDetail data = scheduledJobDetailJpaRepository.save(scheduledJobDetail);

    applicationContext.publishEvent(new ScheduledJobSaveEvent(this, data));

    return data;
  }

  @Override
  public ScheduledJobDetail update(ScheduledJobDetail scheduledJobDetail) {
    ScheduledJobDetail data = getById(scheduledJobDetail.getId());
    if (Objects.nonNull(data)) {
      BeanUtil.copyProperties(scheduledJobDetail, data, CopyOptions.create().ignoreNullValue());
      scheduledJobDetailJpaRepository.save(data);

      applicationContext.publishEvent(new ScheduledJobUpdateEvent(this, data));

      return data;
    }
    return null;
  }

  @Override
  public void delete(Long id) {
    ScheduledJobDetail data = getById(id);
    if (Objects.nonNull(data)) {
      scheduledJobDetailJpaRepository.deleteById(id);

      applicationContext.publishEvent(new ScheduledJobDeleteEvent(this, data));
    }
  }

  @Override
  public void updateState(Long id) {
    ScheduledJobDetail data = getById(id);
    if (Objects.nonNull(data)) {
      applicationContext.publishEvent(new ScheduledJobUpdateStateEvent(this, data));
    }
  }
}
