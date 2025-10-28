package com.aula.redis_app.controllers;

import com.aula.redis_app.services.PasswordRecoveryService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class PasswordRecoveryController {
    private final PasswordRecoveryService service;

    public PasswordRecoveryController(PasswordRecoveryService service) {
        this.service = service;
    }

    @PostMapping("/forgot")
    public String forgotPassword(@RequestParam String email){
        String code = service.generateCode(email);

        return "Código de recuperação enviado para "+ email+": "+code;
    }

    @PostMapping("/verify")
    public String verifyCode(@RequestParam String email, @RequestParam String code){
        boolean valid = service.validadeCode(email, code);

        if(valid){
            service.clearCode(email);
            return "Código válido! Agora pode redefinir sua senha";
        }else{
            return "X Codigo inválido";
        }
    }
}
