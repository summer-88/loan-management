package com.lipalater.loan.migration.service;

import com.lipalater.loan.migration.callback.core.Callback;
import com.lipalater.loan.migration.callback.core.CallbackFactory;
import com.lipalater.loan.migration.dto.BlacklistDTO;
import com.lipalater.loan.migration.dto.ClientDTO;
import com.lipalater.loan.migration.dto.ClientIdentifierTypeDTO;
import com.lipalater.loan.migration.dto.ClientIdentifierValidationDTO;
import com.lipalater.loan.migration.dto.LoanDTO;
import com.lipalater.loan.migration.dto.OfficeDTO;
import com.lipalater.loan.migration.dto.PageResult;
import com.lipalater.loan.migration.dto.RoleDTO;
import com.lipalater.loan.migration.dto.SaveingsAccountDTO;
import com.lipalater.loan.migration.dto.ShareAccountsDTO;
import com.lipalater.loan.migration.dto.ShareProductDTO;
import com.lipalater.loan.migration.dto.StaffDTO;
import com.lipalater.loan.migration.dto.UserDTO;
import com.lipalater.loan.migration.retrofit.RetrofitService;
import com.lipalater.loan.migration.util.FastjsonUtil;
import java.lang.reflect.Method;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.annotation.Resource;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class BizService {

  private final Logger logger = LoggerFactory.getLogger(BizService.class);

  private final AtomicBoolean processing = new AtomicBoolean(false);

  @Resource
  private RetrofitService retrofitService;

  @Resource
  private CallbackFactory callbackFactory;

  public void call(String entity) {
    if (processing.get()) {
      logger.warn("===> 已经有接口在循环处理中，请稍后...");
      return;
    }

    processing.set(true);

    switch (entity) {
      case "client-identifier-validation": {
        doQuery("queryClientIdentifierValidationList", false, ClientIdentifierValidationDTO.class,
            callbackFactory.getCallback(entity));
        break;
      }

      case "client-identifier-type": {
        doQuery("queryClientIdentifierTypeList", false, ClientIdentifierTypeDTO.class,
            callbackFactory.getCallback(entity));
        break;
      }

      case "client": {
        doQuery("queryClientList", true, ClientDTO.class, callbackFactory.getCallback(entity));
        break;
      }

      case "blacklist": {
        doQuery("queryBlacklist", true, BlacklistDTO.class, callbackFactory.getCallback(entity));
        break;
      }

      case "loan": {
        doQuery("queryLoanList", true, LoanDTO.class, callbackFactory.getCallback(entity));
        break;
      }

      case "savingsaccounts": {
        doQuery("querySavingsAccountsList", true, SaveingsAccountDTO.class,
            callbackFactory.getCallback(entity));
        break;
      }

      case "share-product": {
        doQuery("queryShareProductList", false, ShareProductDTO.class,
            callbackFactory.getCallback(entity));
        break;
      }

      case "share-account": {
        doQuery("queryShareAccountsList", false, ShareAccountsDTO.class,
            callbackFactory.getCallback(entity));
        break;
      }

      case "group": {
        doQuery("queryGroupList", false, Object.class, callbackFactory.getCallback(entity));
        break;
      }

      case "role": {
        doQuery("queryRoleList", false, RoleDTO.class, callbackFactory.getCallback(entity));
        break;
      }

      case "user": {
        doQuery("queryUserList", false, UserDTO.class, callbackFactory.getCallback(entity));
        break;
      }

      case "office": {
        doQuery("queryOfficeList", false, OfficeDTO.class, callbackFactory.getCallback(entity));
        break;
      }

      case "staff": {
        doQuery("queryStaffList", false, StaffDTO.class, callbackFactory.getCallback(entity));
        break;
      }

      default: {
        logger.warn("===> 找不到对应的Entity");
        processing.set(false);
      }
    }
  }

  private <T> void doQuery(String method, boolean pagedQuery, Class<T> clazz,
      Callback<T> callback) {
    try {
      Method m;
      int offset = 0;
      int pageSize = 500;
      if (pagedQuery) {
        m = retrofitService.getClass().getMethod(method, int.class, int.class);
        try {
          PageResult result;
          do {
            logger.warn("===> query for : {} => offset:{}", clazz.toString(), offset);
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
}
