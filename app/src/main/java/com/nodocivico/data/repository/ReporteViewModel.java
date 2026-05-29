package com.nodocivico.data.repository;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.nodocivico.data.model.Reporte;

import java.util.List;

public class ReporteViewModel extends AndroidViewModel {

    private final ReporteRepository repo;
    private final MutableLiveData<Reporte> reporteSeleccionado = new MutableLiveData<>();

    public ReporteViewModel(Application app) {
        super(app);
        repo = new ReporteRepository(app);
    }

    public void insertar(Reporte r) { repo.insertar(r); }
    public void actualizar(Reporte r) { repo.actualizar(r); }
    public void eliminar(Reporte r) { repo.eliminar(r); }

    public LiveData<List<Reporte>> obtenerTodos() { return repo.obtenerTodos(); }
    public LiveData<Reporte> obtenerPorId(int id) { return repo.obtenerPorId(id); }
    public LiveData<List<Reporte>> obtenerPendientes() { return repo.obtenerPendientes(); }
    public LiveData<Integer> contarTodos() { return repo.contarTodos(); }
    public LiveData<Integer> contarPendientes() { return repo.contarPendientes(); }
    public LiveData<Integer> contarSincronizados() { return repo.contarSincronizados(); }

    public void seleccionarReporte(Reporte r) { reporteSeleccionado.setValue(r); }
    public LiveData<Reporte> getReporteSeleccionado() { return reporteSeleccionado; }
}
