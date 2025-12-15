package com.tallerfinal.iudigital.service;

import com.tallerfinal.iudigital.entity.Empleado;
import com.tallerfinal.iudigital.repository.EmpleadoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class EmpleadoService {

    @Autowired
    private EmpleadoRepository empleadoRepository;

    public List<Empleado> listarTodos() {
        return empleadoRepository.findAll();
    }

    public Empleado obtenerPorId(Long id) {
        return empleadoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Empleado no encontrado con id: " + id));
    }

    @Transactional
    public Empleado crear(Empleado empleado) {
        // Validar email único
        if (empleado.getEmail() != null && empleadoRepository.existsByEmail(empleado.getEmail())) {
            throw new RuntimeException("El email ya está registrado");
        }
        return empleadoRepository.save(empleado);
    }

    @Transactional
    public Empleado actualizar(Long id, Empleado empleadoActualizado) {
        Empleado empleadoExistente = obtenerPorId(id);

        // Validar email único (si cambió)
        if (empleadoActualizado.getEmail() != null
                && !empleadoActualizado.getEmail().equals(empleadoExistente.getEmail())
                && empleadoRepository.existsByEmail(empleadoActualizado.getEmail())) {
            throw new RuntimeException("El email ya está registrado");
        }

        empleadoExistente.setNombre(empleadoActualizado.getNombre());
        empleadoExistente.setApellido(empleadoActualizado.getApellido());
        empleadoExistente.setEmail(empleadoActualizado.getEmail());
        empleadoExistente.setCargo(empleadoActualizado.getCargo());
        empleadoExistente.setSalario(empleadoActualizado.getSalario());

        return empleadoRepository.save(empleadoExistente);
    }

    @Transactional
    public void eliminar(Long id) {
        Empleado empleado = obtenerPorId(id);
        empleadoRepository.delete(empleado);
    }
}
