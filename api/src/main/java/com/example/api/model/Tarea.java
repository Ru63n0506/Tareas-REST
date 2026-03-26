package com.example.api.model;

public class Tarea 
{
    private int Id;
    private String Materia;
    private String Titulo;
    private String FechaEntrega;
    private boolean Estado;

    public void setId(int ID)
    {
        this.Id=ID;
    }

    public void setMateria(String mat)
    {
        this.Materia=mat;
    }

    public void setTitulo(String tit)
    {
        this.Titulo=tit;
    }

    public void setFechaEntrega(String fe)
    {
        this.FechaEntrega=fe;
    }

    public void setEstado(boolean Estado)
    {
        this.Estado=true;
    }

    public int getId()
    {
        return Id;
    }

    public String getMateria()
    {
        return Materia;
    }

    public String getTitulo()
    {
        return Titulo;
    }

    public String getFechaEntrega()
    {
        return FechaEntrega;
    }

    public boolean getEstado()
    {
        return Estado;
    }
    
}
