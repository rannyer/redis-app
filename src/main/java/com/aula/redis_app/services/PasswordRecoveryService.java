package com.aula.redis_app.services;

import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.Random;

@Service
public class PasswordRecoveryService {
    private final StringRedisTemplate redisTemplate;
    private final Random random = new Random();
    private static final Duration EXPIRATION = Duration.ofMinutes(5);


    public PasswordRecoveryService(StringRedisTemplate redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    public String generateCode(String email){
        String code = String.format("%06d", random.nextInt(999999));
        String key = "recovery:"+email;

        redisTemplate.opsForValue().set(key, code, EXPIRATION);

        //Produzir evento para o serviço de email enviar um email com o
        //codigo gerado.


        return  code;
    }

    public boolean validadeCode(String email, String code){
        String key = "recovery"+email;
        String storedCode = redisTemplate.opsForValue().get(key);

        return storedCode != null && storedCode.equals(code);
    }

    public void clearCode(String email){
        redisTemplate.delete("recovery:"+email);
    }


}
