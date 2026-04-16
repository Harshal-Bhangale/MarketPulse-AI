package com.marketpulse.user_service.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "AUTH-SERVICE")
public interface AuthClient {

    @DeleteMapping("/auth/delete/{username}")
    void deleteUser(@PathVariable String username);
}
