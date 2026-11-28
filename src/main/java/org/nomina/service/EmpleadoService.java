package org.nomina.service;

import org.nomina.repository.EmpleadoRepository;
import org.nomina.model.entities.Empleado;
import org.nomina.model.entities.Nomina;
import org.springframework.stereotype.Service;

import java.sql.SQLException;
import java.util.List;

@Service
public class EmpleadoService {
    private final EmpleadoRepository empleadoRepository;

    /**
     *Crea el servicio con el repositorio inyectado
     *
     * @param empleadoRepository
     */
    public EmpleadoService(EmpleadoRepository empleadoRepository) {
        this.empleadoRepository = empleadoRepository;
    }

    /**
     * Obtenemos todos los empleados que se encuentran en la base de datos
     *
     * @return
     * @throws SQLException
     */
    public List<Empleado> listarEmpleados() throws SQLException {
        return empleadoRepository.mostrarEmpleados();
    }

    /**
     * Busca un empleado por su DNI
     *
     * @param dni
     * @return
     * @throws SQLException
     */
    public Empleado buscarEmpleado(String dni) throws SQLException {
        validarDni(dni);
        Empleado e = empleadoRepository.obtenerEmpleado(dni.trim());
        if (e == null) {
            throw new IllegalArgumentException("No existe ningún empleado con DNI " + dni.trim());
        }
        return e;
    }

    /**
     * Valida y actualiza los datos de un empleado
     *
     * @param e
     * @throws SQLException
     */
    public void editarEmpleado(Empleado e) throws SQLException {
        validarEmpleado(e);
        if (!empleadoRepository.editar(e)) {
            throw new IllegalArgumentException("No se pudo actualizar: el empleado no existe");
        }
    }

    /**
     * Calcula el sueldo de un empleado según su categoría y años trabajados
     *
     * @param e
     * @return
     */
    public double calcularSueldo(Empleado e) {
        return Nomina.sueldo(e);
    }

    /**
     * Comprueba que el DNI no sea nulo ni esté vacio
     *
     * @param dni
     */
    private void validarDni(String dni) {
        if (dni == null || dni.isBlank()) {
            throw new IllegalArgumentException("El DNI es obligatorio");
        }
    }

    /**
     * Valido los datos de un empleado
     *
     * @param e
     */
    private void validarEmpleado(Empleado e) {
        if (e == null) {
            throw new IllegalArgumentException("El empleado no puede ser nulo");
        }
        validarDni(e.getDni());
        if (e.getCategoria() < 1 || e.getCategoria() > 10) {
            throw new IllegalArgumentException("La categoría debe estar entre 1 y 10");
        }
        if (e.getAnyos() < 0) {
            throw new IllegalArgumentException("Los años no pueden ser negativos");
        }
    }
}
