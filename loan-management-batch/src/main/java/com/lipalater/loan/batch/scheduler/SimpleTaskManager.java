package com.lipalater.loan.batch.scheduler;

import com.google.gson.Gson;
import com.lipalater.loan.infrastructure.job.entity.ScheduledJobDetail;
import org.quartz.JobDataMap;
import org.quartz.JobExecutionException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.config.AutowireCapableBeanFactory;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Service;
import org.springframework.util.ReflectionUtils;
import org.springframework.util.StringUtils;

import java.lang.reflect.Method;
import java.util.Map;

@Service
public class SimpleTaskManager implements ApplicationContextAware {

    private final Logger logger = LoggerFactory.getLogger(SimpleTaskManager.class);

    private ApplicationContext applicationContext;

    private final Gson gson = new Gson();

    @Override
    public void setApplicationContext(@NonNull ApplicationContext applicationContext) throws BeansException {
        this.applicationContext = applicationContext;
    }

    public void execute(ScheduledJobDetail jobDetail, JobDataMap map) throws JobExecutionException {
        try {
            Object target;
            String className = jobDetail.getClazz();
            if (!className.contains(".")) {
                target = applicationContext.getBean(className);
            } else {
                target = this.applicationContext.getAutowireCapableBeanFactory().autowire(Class.forName(className), AutowireCapableBeanFactory.AUTOWIRE_CONSTRUCTOR, false);
            }

            ReflectionUtils.doWithMethods(target.getClass(), (Method method) -> {
                if (jobDetail.getMethod().equals(method.getName())) {
                    try {
                        Class<?>[] types = method.getParameterTypes();
                        Object[] args = new Object[types.length];

                        if (types.length == 0) {
                            map.put("result", method.invoke(target));
                        } else {
                            for (int i = 0; i < types.length; i++) {
                                Class<?> type = types[i];
                                if (ApplicationContext.class.isAssignableFrom(type)) {
                                    args[i] = applicationContext;
                                } else if (Map.class.isAssignableFrom(type)) {
                                    args[i] = gson.fromJson(StringUtils.hasText(jobDetail.getJsonParam()) ? jobDetail.getJsonParam() : "{}", Map.class);
                                } else {
                                    logger.error("不能匹配参数");
                                }
                            }
                            map.put("result", method.invoke(target, args));
                        }
                    } catch (Exception e) {
                        logger.error("", e);
                    }
                }
            });
        } catch (Exception e) {
            throw new JobExecutionException(e);
        }
    }

    public void execute(ScheduledJobDetail jobDetail) throws JobExecutionException {
        this.execute(jobDetail, new JobDataMap());
    }
}
