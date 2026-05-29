package com.nodocivico.data.repository;

import android.app.Application;
import androidx.lifecycle.LiveData;

import com.nodocivico.data.model.AppDatabase;
import com.nodocivico.data.model.Reporte;
import com.nodocivico.data.model.ReporteDao;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ReporteRepository {

    private final ReporteDao dao;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();

    public ReporteRepository(Application app) {
        AppDatabase db = AppDatabase.getInstance(app);
        dao = db.reporteDao();
    }

    public void insertar(Reporte r) {
        executor.execute(() -> dao.insertar(r));
    }

    public void actualizar(Reporte r) {
        executor.execute(() -> dao.actualizar(r));
    }

    public void eliminar(Reporte r) {
        executor.execute(() -> dao.eliminar(r));
    }

    public LiveData<List<Reporte>> obtenerTodos() { return dao.obtenerTodos(); }
    public LiveData<Reporte> obtenerPorId(int id) { return dao.obtenerPorId(id); }
    public LiveData<List<Reporte>> obtenerPendientes() { return dao.obtenerPendientesSincronizacion(); }
    public LiveData<Integer> contarTodos() { return dao.contarTodos(); }
    public LiveData<Integer> contarPendientes() { return dao.contarPendientes(); }
    public LiveData<Integer> contarSincronizados() { return dao.contarSincronizados(); }
}
