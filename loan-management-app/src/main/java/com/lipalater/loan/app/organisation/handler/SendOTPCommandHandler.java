package com.lipalater.loan.app.organisation.handler;

import cn.hutool.core.util.RandomUtil;
import com.lipalater.loan.app.command.annotation.CommandType;
import com.lipalater.loan.app.command.handler.CommandSourceHandler;
import com.lipalater.loan.app.organisation.command.SendOTPCommand;
import com.lipalater.loan.domain.exception.ExceptionFactory;
import com.lipalater.loan.domain.organisation.enums.OTPBusinessType;
import com.lipalater.loan.domain.organisation.model.User;
import com.lipalater.loan.domain.organisation.repository.UserRepository;
import com.lipalater.loan.domain.util.RedisCacheUtil;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.shared.SingleResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@CommandType(entity = EntityName.USER, action = ActionName.SEND_OTP)
public class SendOTPCommandHandler implements
    CommandSourceHandler<SendOTPCommand, String> {

  private final UserRepository userRepository;

  private final RedisCacheUtil redisCacheUtil;

  @Override
  public SingleResponse<String> processCommand(SendOTPCommand command) {
    User user = userRepository.findByEmail(command.getEmail())
        .orElseThrow(() -> ExceptionFactory.notFound(EntityName.USER, command.getEmail()));
    redisCacheUtil.del(OTPBusinessType.FORGET_PASSWORD + ":" + user.getEmail());
    String otpCode = RandomUtil.randomNumbers(6);
    redisCacheUtil.set(OTPBusinessType.FORGET_PASSWORD + ":" + user.getEmail(), otpCode, 300l);
    return SingleResponse.of(otpCode);
  }
}
