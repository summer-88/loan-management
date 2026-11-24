package com.lipalater.loan.app.organisation.handler;

import cn.hutool.core.text.CharSequenceUtil;
import com.lipalater.loan.app.command.annotation.CommandType;
import com.lipalater.loan.app.command.handler.CommandSourceHandler;
import com.lipalater.loan.app.organisation.command.CheckEmailOTPCommand;
import com.lipalater.loan.app.utils.RedisCacheUtil;
import com.lipalater.loan.domain.exception.Assert;
import com.lipalater.loan.domain.organisation.enums.OTPBusinessType;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.shared.SingleResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@CommandType(entity = EntityName.USER, action = ActionName.CHECK_EMAIL_OTP)
public class CheckEmailOTPCommandHandler implements
    CommandSourceHandler<CheckEmailOTPCommand, String> {

  private final RedisCacheUtil redisCacheUtil;

  @Override
  public SingleResponse<String> processCommand(CheckEmailOTPCommand command) {
    String otpCode = redisCacheUtil.get(
        OTPBusinessType.FORGET_PASSWORD + ":" + command.getEmail(), String.class);
    Assert.isTrue(CharSequenceUtil.isNotBlank(otpCode), "OTP is expired");
    Assert.isTrue(otpCode.equals(command.getOtp()), "OTP is incorrect");

    return SingleResponse.of(command.getEmail());
  }
}
