package org.nomina.controller;

import org.nomina.model.entities.Empleado;
import org.nomina.service.EmpleadoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.sql.SQLException;

@Controller
public class EditarController{

    private final EmpleadoService empleadoService;

    /**
     * Crea el controlador con el servicio inyectado
     *
     * @param empleadoService
     */
    public EditarController(EmpleadoService empleadoService) {
        this.empleadoService = empleadoService;
    }

    /**
     * Muestra el formulario donde se introduce el DNI del empleado a editar
     *
     * @return
     */
    // formulario DNI
    @GetMapping("/editar")
    public String formulario() {
        return "formularioEditar";
    }

    /**
     * Busca un empleado por su DNI y muestra el formulario de edicion
     *
     * @param dni
     * @param model
     * @return
     * @throws SQLException
     */
    // formulario con los datos del empleado
    @GetMapping(value = "/editar", params = "dni")
    public String buscar(@RequestParam String dni, Model model) throws SQLException {
        model.addAttribute("empleado", empleadoService.buscarEmpleado(dni));
        return "editar";
    }

    /**
     *Guarda los cambios de un empleado y si todo va bien redirige al inicio
     *
     * @param dni
     * @param nombre
     * @param sexo
     * @param categoria
     * @param anyos
     * @return
     * @throws SQLException
     */
    // guarda los cambios
    @PostMapping("/editar")
    public String guardar(@RequestParam String dni,
                          @RequestParam String nombre,
                          @RequestParam String sexo,
                          @RequestParam int categoria,
                          @RequestParam int anyos) throws SQLException {

        if (sexo.isBlank()) {
            throw new IllegalArgumentException("El sexo es obligatorio");
        }

        Empleado empleado = new Empleado(nombre.trim(), dni.trim(), sexo.trim().charAt(0), categoria, anyos);
        empleadoService.editarEmpleado(empleado);
        return "redirect:/index.jsp";
    }
}
