package com.lipalater.loan.migration.service;

import com.lipalater.loan.migration.dto.ClientDTO;
import com.lipalater.loan.migration.dto.PageResult;
import com.lipalater.loan.migration.dto.SaveingsAccountDTO;
import com.lipalater.loan.migration.retrofit.RetrofitService;
import com.lipalater.loan.migration.util.FastjsonUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.lang.reflect.Method;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

@Service
public class BizService {

    private final Logger logger = LoggerFactory.getLogger(BizService.class);

    private final AtomicBoolean processing = new AtomicBoolean(false);

    @Resource
    private RetrofitService retrofitService;

    public void call(String entity) {
        if (processing.get()) {
            logger.warn("===> 已经有接口在循环处理中，请稍后...");
            return;
        }

        processing.set(true);

        switch (entity) {
            case "client": {
                doQuery("queryClientList", true, ClientDTO.class, data -> logger.info("===> data size: {}", data.size()));
                break;
            }

            case "group": {
                doQuery("queryGroupList", false, Object.class, null);
                break;
            }

            case "savingsaccounts": {
                doQuery("querySavingsAccountsList", true, SaveingsAccountDTO.class, data -> logger.info("===> data size: {}", data.size()));
                break;
            }

            default: {
                logger.warn("===> 找不到对应的Entity");
                processing.set(false);
            }
        }
    }

    private <T> void doQuery(String method, boolean pagedQuery, Class<T> clazz, Callback<T> callback) {
        try {
            Method m;
            int offset = 0;
            int pageSize = 500;
            if (pagedQuery) {
                m = retrofitService.getClass().getMethod(method, int.class, int.class);
                try {
                    PageResult result;
                    do {
                        Object o = m.invoke(retrofitService, offset, pageSize);
                        result = FastjsonUtil.json2bean(o.toString(), PageResult.class);
                        if (callback != null) {
                            callback.process(FastjsonUtil.getList(result.getPageItems(), clazz));
                        }
                        offset = offset + pageSize;
                        TimeUnit.SECONDS.sleep(5);
                    } while (result != null && !result.getPageItems().equals("[]"));
                } catch (Exception exception) {
                    logger.error("", exception);
                }
            } else {
                m = retrofitService.getClass().getMethod(method);
                Object o = m.invoke(retrofitService);
                List<T> data = FastjsonUtil.getList(o.toString(), clazz);
                if (callback != null) {
                    callback.process(data);
                }
            }
        } catch (Exception exception) {
            logger.error("", exception);
        } finally {
            processing.set(false);
        }
    }

    @FunctionalInterface
    public interface Callback<T> {
        void process(List<T> data);
    }
}
