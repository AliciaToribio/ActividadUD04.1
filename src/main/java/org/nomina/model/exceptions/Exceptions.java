package org.nomina.model.exceptions;

import org.slf4j.LoggerFactory;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.sql.SQLException;
import org.slf4j.Logger;

@ControllerAdvice
public class Exceptions {
    private static final Logger log = LoggerFactory.getLogger(Exceptions.class);

    /**
     * Gestiona los datos no validos
     *
     * @param ex
     * @param model
     * @return
     */
    @ExceptionHandler(IllegalArgumentException.class)
    public String datosNoValidos(IllegalArgumentException ex, Model model) {
        model.addAttribute("error", ex.getMessage());
        model.addAttribute("volver", "javascript:history.back()");
        return "error";
    }

    /**
     * Gestiona los errores de conversion de tipo
     *
     * @param model
     * @return
     */
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public String tipoIncorrecto(Model model) {
        model.addAttribute("error", "Los datos numéricos no son válidos");
        model.addAttribute("volver", "javascript:history.back()");
        return "error";
    }

    /**
     * Gestiona los errores de acceso a la base de datos
     *
     * @param ex
     * @param model
     * @return
     */
    @ExceptionHandler(SQLException.class)
    public String errorBaseDatos(SQLException ex, Model model) {
        log.error("Error de base de datos", ex);
        model.addAttribute("error", "Error al acceder a la base de datos");
        model.addAttribute("volver", "/");
        return "error";
    }

}


