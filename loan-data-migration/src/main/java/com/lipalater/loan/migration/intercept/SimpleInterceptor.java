package com.lipalater.loan.migration.intercept;

import com.github.lianjiatech.retrofit.spring.boot.interceptor.BasePathMatchInterceptor;
import okhttp3.Request;
import okhttp3.Response;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class SimpleInterceptor extends BasePathMatchInterceptor {
    @Override
    protected Response doIntercept(Chain chain) throws IOException {
        Request request = chain.request();
        String token = request.header("Authorization");
        if (token == null || token.isEmpty()) {
            request = request.newBuilder()
                    .header("Authorization", "Basic TGlwYUxhdGVyOjA3MjIxMjM0NTZQdXJpdHkh")
                    .header("x-api-key", "nxfQw8Uiln9PnXBMMMRp64BMbOEqqjNK58HuRUUN")
                    .header("X-Fineract-Platform-TenantId", "odysseycapital")
                    .build();
        }
        return chain.proceed(request);
    }
}
