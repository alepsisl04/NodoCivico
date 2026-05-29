package com.nodocivico.ui.detalle;

import android.os.Bundle;
import android.view.*;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;

import com.nodocivico.R;
import com.nodocivico.data.model.Reporte;
import com.nodocivico.data.repository.ReporteViewModel;
import com.nodocivico.databinding.FragmentDetalleBinding;

/**
 * Fragment de detalle/seguimiento de un reporte seleccionado.
 */
public class DetalleFragment extends Fragment {

    private FragmentDetalleBinding binding;
    private ReporteViewModel vm;
    private Reporte reporte;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentDetalleBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        vm = new ViewModelProvider(requireActivity()).get(ReporteViewModel.class);

        vm.getReporteSeleccionado().observe(getViewLifecycleOwner(), r -> {
            if (r == null) return;
            reporte = r;
            binding.tvIcono.setText(r.titulo.substring(0, 1).toUpperCase());
            binding.tvTitulo.setText(r.titulo);
            binding.tvDescripcion.setText(r.descripcion);
            binding.tvCategoria.setText("Categoría: " + r.categoria);
            binding.tvPrioridad.setText("Prioridad: " + r.prioridad);
            binding.tvFecha.setText("Fecha: " + r.fecha);
            binding.tvEstado.setText(r.estado);
            binding.tvSincronizado.setText(r.sincronizado ? "✓ Sincronizado" : "⏳ Pendiente de sincronización");
        });

        binding.btnCerrar.setOnClickListener(v -> {
            if (reporte != null) {
                reporte.estado = "Cerrado";
                vm.actualizar(reporte);
                Toast.makeText(requireContext(), "Estado actualizado a Cerrado", Toast.LENGTH_SHORT).show();
                Navigation.findNavController(v).navigateUp();
            }
        });

        binding.btnEnProceso.setOnClickListener(v -> {
            if (reporte != null) {
                reporte.estado = "En proceso";
                vm.actualizar(reporte);
                Toast.makeText(requireContext(), "Estado actualizado a En proceso", Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
