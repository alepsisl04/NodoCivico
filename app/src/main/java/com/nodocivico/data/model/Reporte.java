package com.nodocivico.data.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

/**
 * Entidad principal del dominio.
 * Representa un reporte comunitario creado por un ciudadano.
 */
@Entity(tableName = "reportes")
public class Reporte {

    @PrimaryKey(autoGenerate = true)
    public int id;

    public String titulo;
    public String descripcion;
    public String categoria;    // Alumbrado, Aseo, Seguridad, Servicios públicos
    public String prioridad;    // Baja, Media, Alta
    public String estado;       // Abierto, En proceso, Cerrado
    public String ubicacion;
    public String fecha;
    public boolean sincronizado; // false = pendiente de subir al servidor

    public Reporte() {}

    public Reporte(String titulo, String descripcion, String categoria,
                   String prioridad, String ubicacion, String fecha) {
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.categoria = categoria;
        this.prioridad = prioridad;
        this.ubicacion = ubicacion;
        this.fecha = fecha;
        this.estado = "Abierto";
        this.sincronizado = false;
    }
}
