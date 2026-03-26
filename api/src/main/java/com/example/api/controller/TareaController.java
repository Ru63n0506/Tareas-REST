package com.example.api.controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.api.model.Tarea;
import com.example.api.service.TareaService;

import java.util.List;

@RestController
@RequestMapping("/tareas")
public class TareaController 
{
    private final TareaService service;

    public TareaController(TareaService service)
    {
        this.service=service;
    }

    @GetMapping
    public List<Tarea> obtenerTareas()
    {
        return service.obtenerTareas();
    }

    @PostMapping
    public Tarea crear(@RequestBody Tarea tarea)
    {
        return service.crearTarea(tarea);
    }

    @PutMapping("/{id}")
    public Tarea actualizar(@PathVariable int id, @RequestBody Tarea tarea)
    {
        return service.actualizarTarea(id, tarea);
    }

    @DeleteMapping("/{id}")
    public String eliminar(@PathVariable int id)
    {
        boolean eliminado = service.eliminarTarea(id);
        return eliminado ? "Eliminado" : "No encontrado";
    }


}
