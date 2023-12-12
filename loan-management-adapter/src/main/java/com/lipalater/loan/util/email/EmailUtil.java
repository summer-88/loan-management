package com.lipalater.loan.util.email;

import cn.hutool.core.thread.ThreadUtil;
import com.azure.communication.email.EmailAsyncClient;
import com.azure.communication.email.models.EmailMessage;
import com.azure.communication.email.models.EmailSendResult;
import com.azure.communication.email.models.EmailSendStatus;
import com.azure.core.util.polling.PollerFlux;
import com.azure.core.util.polling.SyncPoller;
import com.lipalater.loan.config.AzureConfig;
import com.lipalater.loan.domain.exception.BizException;
import jakarta.annotation.Resource;
import java.text.MessageFormat;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class EmailUtil {

  @Resource
  EmailAsyncClient emailAsyncClient;

  @Resource
  AzureConfig azureConfig;

  public void sendEmail(String to, String subject, String body) {
    String templateFtlStr = azureConfig.getTemplateFtlStr("emailTemplate.ftl");
    String htmlBody = MessageFormat.format(templateFtlStr, subject, body);

    EmailMessage message = new EmailMessage()
        .setSenderAddress(azureConfig.getEmailFrom())
        .setToRecipients(to)
        .setSubject(subject)
        .setBodyHtml(htmlBody);

    sendAsyncEmail(message);
  }

  public void sendAsyncEmail(EmailMessage message) {
    ThreadUtil.execAsync(() -> {
      try {
        PollerFlux<EmailSendResult, EmailSendResult> pollerFlux = emailAsyncClient.beginSend(
            message);
        SyncPoller<EmailSendResult, EmailSendResult> syncPoller = pollerFlux.getSyncPoller();

        if (syncPoller.getFinalResult().getStatus() == EmailSendStatus.SUCCEEDED) {
          log.info("sent the email (operation id: {}) succeed",
              syncPoller.getFinalResult().getId());
        } else if (syncPoller.getFinalResult().getStatus() == EmailSendStatus.RUNNING) {
          log.info("sent the email (operation id: {}) running",
              syncPoller.getFinalResult().getId());
        } else {
          throw new BizException(syncPoller.getFinalResult().getError().getMessage());
        }
        log.info("Email send poller status: {}", syncPoller.getFinalResult().getStatus());
      } catch (Exception exception) {
        log.error("send email error", exception);

        throw new BizException("send email error");
      }
    });
  }
}
