package com.nodocivico.ui.reportes;

import android.os.Bundle;
import android.view.*;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.nodocivico.R;
import com.nodocivico.data.repository.ReporteViewModel;
import com.nodocivico.databinding.FragmentReportesBinding;

/**
 * Fragment que lista todos los reportes almacenados localmente.
 */
public class ReportesFragment extends Fragment {

    private FragmentReportesBinding binding;
    private ReporteViewModel vm;
    private ReporteAdapter adapter;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentReportesBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        vm = new ViewModelProvider(requireActivity()).get(ReporteViewModel.class);

        adapter = new ReporteAdapter(reporte -> {
            vm.seleccionarReporte(reporte);
            Navigation.findNavController(view).navigate(R.id.action_reportes_to_detalle);
        });

        binding.recyclerReportes.setLayoutManager(new LinearLayoutManager(requireContext()));
        binding.recyclerReportes.setAdapter(adapter);

        vm.obtenerTodos().observe(getViewLifecycleOwner(), reportes -> {
            adapter.submitList(reportes);
            binding.emptyState.setVisibility(reportes == null || reportes.isEmpty() ? View.VISIBLE : View.GONE);
        });

        binding.fabNuevo.setOnClickListener(v ->
                Navigation.findNavController(v).navigate(R.id.nav_nuevo));
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
