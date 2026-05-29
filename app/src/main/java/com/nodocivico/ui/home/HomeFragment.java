package com.nodocivico.ui.home;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;

import com.nodocivico.R;
import com.nodocivico.data.repository.ReporteViewModel;
import com.nodocivico.databinding.FragmentHomeBinding;

/**
 * Fragment Home — muestra estadísticas rápidas y accesos directos.
 */
public class HomeFragment extends Fragment {

    private FragmentHomeBinding binding;
    private ReporteViewModel vm;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentHomeBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        vm = new ViewModelProvider(requireActivity()).get(ReporteViewModel.class);

        // Observar contadores
        vm.contarTodos().observe(getViewLifecycleOwner(),
                n -> binding.tvTotalReportes.setText(String.valueOf(n != null ? n : 0)));
        vm.contarPendientes().observe(getViewLifecycleOwner(),
                n -> binding.tvPendientes.setText(String.valueOf(n != null ? n : 0)));
        vm.contarSincronizados().observe(getViewLifecycleOwner(),
                n -> binding.tvSincronizados.setText(String.valueOf(n != null ? n : 0)));

        // Botones de acceso rápido
        binding.btnNuevoReporte.setOnClickListener(v ->
                Navigation.findNavController(v).navigate(R.id.nav_nuevo));
        binding.btnVerReportes.setOnClickListener(v ->
                Navigation.findNavController(v).navigate(R.id.nav_reportes));
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
