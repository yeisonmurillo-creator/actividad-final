package com.tallerfinal.iudigital.config;

import com.tallerfinal.iudigital.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private UsuarioService usuarioService;

    @Override
    public void run(String... args) throws Exception {
        // Inicializar roles en la base de datos
        usuarioService.inicializarRoles();
        System.out.println("✓ Roles inicializados: ROLE_ADMIN, ROLE_USER");
    }
}