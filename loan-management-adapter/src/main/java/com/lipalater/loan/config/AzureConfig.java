package com.lipalater.loan.config;

import cn.hutool.core.io.resource.ClassPathResource;
import cn.hutool.core.io.resource.Resource;
import com.azure.communication.email.EmailAsyncClient;
import com.azure.communication.email.EmailClientBuilder;
import com.lipalater.loan.domain.exception.BizException;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import lombok.Data;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@Data
public class AzureConfig {

  @Value("${azure.email.from}")
  private String emailFrom;

  @Value("${azure.email.connectionString}")
  private String emailConnectionString;

  @Bean
  public EmailAsyncClient getEmailAsyncClient() {
    return new EmailClientBuilder()
        .connectionString(emailConnectionString)
        .buildAsyncClient();
  }

  public String getTemplateFtlStr(String templateFtl) {
    Resource resource = new ClassPathResource(templateFtl);
    StringBuilder sb = new StringBuilder();
    String line = "";
    try (BufferedReader fileReader = new BufferedReader(
        new InputStreamReader(resource.getStream()))) {
      while ((line = fileReader.readLine()) != null) {
        sb.append(line);
      }
    } catch (Exception e) {
      throw new BizException("email template error");
    }
    return sb.toString();
  }
}
