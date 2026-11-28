package org.nomina.controller;

import org.nomina.service.EmpleadoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.sql.SQLException;

@Controller
public class ListarController {

    private final EmpleadoService empleadoService;

    /**
     * Crea el controlador con el servicio inyectado
     *
     * @param empleadoService
     */
    public ListarController(EmpleadoService empleadoService) {
        this.empleadoService = empleadoService;
    }

    /**
     * Lista todos los empleados de la base de datos
     *
     * @param model
     * @return
     * @throws SQLException
     */
    @GetMapping("/listar")
    public String listar(Model model) throws SQLException {
        model.addAttribute("empleados", empleadoService.listarEmpleados());
        return "listar";
    }
}