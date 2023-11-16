package com.lipalater.loan.domain.util;

import cn.hutool.core.text.CharSequenceUtil;
import com.lipalater.loan.domain.organisation.model.User;
import com.lipalater.loan.domain.organisation.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class UserIdNameHandler {

    private final RedisCacheUtil redisCacheUtil;

    private final UserRepository userRepository;

    public String getUserName(Integer userId) {
        if (userId == null) {
            return null;
        }

        String userName = redisCacheUtil.get(RedisKey.LOGIN + userId);

        if (CharSequenceUtil.isBlank(userName)) {
            User user = userRepository.find(userId).orElse(null);

            if (user != null) {
                redisCacheUtil.set(RedisKey.LOGIN + userId, user.getUserName());

                return user.getUserName();
            }

            return "";
        } else {
            return userName;
        }
    }
}
