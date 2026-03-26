package com.example.api.service;

import org.springframework.stereotype.Service;

import com.example.api.model.Tarea;

import java.util.*;

@Service
public class TareaService 
{
    private List<Tarea> lista = new ArrayList<>();
    private int contadorId = 0;

    public List<Tarea> obtenerTareas()
    {
        return lista;
    }

    public Tarea crearTarea(Tarea tarea)
    {
        tarea.setId(contadorId+1);
        lista.add(tarea);
        contadorId++;
        return tarea;
    }

    public Tarea actualizarTarea(int id,Tarea nueva)
    {
        for(Tarea t:lista)
        {
            if(t.getId()==id)
            {
                t.setMateria(nueva.getMateria());
                t.setTitulo(nueva.getTitulo());
                t.setFechaEntrega(nueva.getFechaEntrega());
                t.setEstado(nueva.getEstado());

                return t;
            }
        }
        return null;
    }

    public boolean eliminarTarea(int id)
    {
        return lista.removeIf(t -> t.getId() == id);
    }
}
