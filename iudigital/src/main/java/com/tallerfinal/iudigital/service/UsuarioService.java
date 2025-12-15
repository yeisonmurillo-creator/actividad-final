package com.tallerfinal.iudigital.service;

import com.tallerfinal.iudigital.dto.UsuarioDTO;
import com.tallerfinal.iudigital.entity.Rol;
import com.tallerfinal.iudigital.entity.Usuario;
import com.tallerfinal.iudigital.repository.RolRepository;
import com.tallerfinal.iudigital.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.Set;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private RolRepository rolRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Transactional
    public Usuario registrarUsuario(UsuarioDTO usuarioDTO) {
        // Validar que el username no exista
        if (usuarioRepository.existsByUsername(usuarioDTO.getUsername())) {
            throw new RuntimeException("El username ya existe");
        }

        // Crear usuario
        Usuario usuario = new Usuario();
        usuario.setUsername(usuarioDTO.getUsername());
        usuario.setPassword(passwordEncoder.encode(usuarioDTO.getPassword()));
        usuario.setEnabled(true);

        // Asignar roles
        Set<Rol> roles = new HashSet<>();
        if (usuarioDTO.getRoles() != null && !usuarioDTO.getRoles().isEmpty()) {
            for (String rolNombre : usuarioDTO.getRoles()) {
                Rol rol = rolRepository.findByNombre(rolNombre)
                        .orElseThrow(() -> new RuntimeException("Rol no encontrado: " + rolNombre));
                roles.add(rol);
            }
        } else {
            // Por defecto, asignar ROLE_USER
            Rol rolUser = rolRepository.findByNombre("ROLE_USER")
                    .orElseThrow(() -> new RuntimeException("Rol USER no encontrado"));
            roles.add(rolUser);
        }
        usuario.setRoles(roles);

        return usuarioRepository.save(usuario);
    }

    public void inicializarRoles() {
        if (rolRepository.count() == 0) {
            rolRepository.save(new Rol("ROLE_ADMIN"));
            rolRepository.save(new Rol("ROLE_USER"));
        }
    }
}
