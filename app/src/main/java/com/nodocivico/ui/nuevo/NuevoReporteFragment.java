package com.nodocivico.ui.nuevo;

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
import com.nodocivico.databinding.FragmentNuevoReporteBinding;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/**
 * Fragment para crear un nuevo reporte comunitario.
 */
public class NuevoReporteFragment extends Fragment {

    private FragmentNuevoReporteBinding binding;
    private ReporteViewModel vm;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentNuevoReporteBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        vm = new ViewModelProvider(requireActivity()).get(ReporteViewModel.class);

        binding.btnGuardar.setOnClickListener(v -> guardarReporte(false));
        binding.btnGuardarOffline.setOnClickListener(v -> guardarReporte(true));
    }

    private void guardarReporte(boolean offline) {
        String titulo = binding.etTitulo.getText().toString().trim();
        String desc = binding.etDescripcion.getText().toString().trim();

        if (titulo.isEmpty() || desc.isEmpty()) {
            Toast.makeText(requireContext(), "Completa el título y la descripción", Toast.LENGTH_SHORT).show();
            return;
        }

        String categoria = binding.spinnerCategoria.getSelectedItem().toString();
        String prioridad = binding.spinnerPrioridad.getSelectedItem().toString();
        String fecha = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(new Date());

        Reporte r = new Reporte(titulo, desc, categoria, prioridad, "Sin ubicación", fecha);
        r.sincronizado = !offline;
        vm.insertar(r);

        String msg = offline ? "Reporte guardado offline" : "Reporte guardado";
        Toast.makeText(requireContext(), msg, Toast.LENGTH_SHORT).show();
        Navigation.findNavController(requireView()).navigate(R.id.nav_reportes);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
