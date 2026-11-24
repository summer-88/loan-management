package com.lipalater.loan.test;

import static org.junit.jupiter.api.Assertions.assertTrue;

import cn.hutool.http.HttpRequest;
import cn.hutool.http.HttpResponse;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.lipalater.loan.domain.system.model.Configuration;
import com.lipalater.loan.domain.system.repository.ConfigurationRepository;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@Slf4j
@SpringBootTest
class DataSynchronisationTest {

  @Resource
  private ConfigurationRepository configurationRepository;

  @Test
  void dataSynchronisationConfiguration() {

    try (HttpResponse httpResponse = HttpRequest.get(
            "https://api.demo.irl.musoniservices.com/v1/configurations")
        .header("x-api-key", "nxfQw8Uiln9PnXBMMMRp64BMbOEqqjNK58HuRUUN")
        .header("X-Fineract-Platform-TenantId", "odysseycapital")
        .basicAuth("LipaLater", "0722123456Purity!")
        .execute()) {
      String body = httpResponse.body();
      log.info("configurations response: {}", body);
      assertTrue(httpResponse.isOk());
      JSONObject jsonObject = JSONUtil.parseObj(body);
      JSONArray globalConfiguration = jsonObject.getJSONArray("globalConfiguration");
      globalConfiguration.forEach(
          globalConfigurationItem -> {
            JSONObject globalConfigurationItemJSONObject = (JSONObject) globalConfigurationItem;
            Configuration configuration = JSONUtil.toBean(globalConfigurationItemJSONObject,
                Configuration.class);
            configurationRepository.save(configuration);
          }
      );
    }
  }

}
