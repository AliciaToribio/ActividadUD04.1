package org.nomina.controller;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.nomina.model.entities.Empleado;
import org.nomina.service.EmpleadoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.io.IOException;
import java.sql.SQLException;

@Controller
public class SalarioController {

    private final EmpleadoService empleadoService;

    /**
     * Crea el controlador con el servicio inyectado
     *
     * @param empleadoService
     */
    public SalarioController(EmpleadoService empleadoService) {
        this.empleadoService = empleadoService;
    }

    /**
     * Muestra el formulario donde se introduce el DNI del empleado a mostrar salario
     *
     * @return
     */
    // muestra el formulario
    @GetMapping("/salario")
    public String formulario() {
        return "formularioSalario";
    }

    /**
     * Busca al empleado por su DNI y muestra su salario
     *
     * @param dni
     * @param model
     * @return
     * @throws SQLException
     */
    // muestra el salario
    @GetMapping(value = "/salario", params = "dni")
    public String mostrarSalario(@RequestParam String dni, Model model) throws SQLException {
        Empleado empleado = empleadoService.buscarEmpleado(dni);
        model.addAttribute("empleado", empleado);
        model.addAttribute("sueldo", empleadoService.calcularSueldo(empleado));
        return "salario";
    }
}
