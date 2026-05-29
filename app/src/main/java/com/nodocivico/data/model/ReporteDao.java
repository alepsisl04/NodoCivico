package com.nodocivico.data.model;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface ReporteDao {

    @Insert
    void insertar(Reporte reporte);

    @Update
    void actualizar(Reporte reporte);

    @Delete
    void eliminar(Reporte reporte);

    @Query("SELECT * FROM reportes ORDER BY id DESC")
    LiveData<List<Reporte>> obtenerTodos();

    @Query("SELECT * FROM reportes WHERE id = :id")
    LiveData<Reporte> obtenerPorId(int id);

    @Query("SELECT * FROM reportes WHERE sincronizado = 0")
    LiveData<List<Reporte>> obtenerPendientesSincronizacion();

    @Query("SELECT COUNT(*) FROM reportes")
    LiveData<Integer> contarTodos();

    @Query("SELECT COUNT(*) FROM reportes WHERE sincronizado = 0")
    LiveData<Integer> contarPendientes();

    @Query("SELECT COUNT(*) FROM reportes WHERE sincronizado = 1")
    LiveData<Integer> contarSincronizados();
}
