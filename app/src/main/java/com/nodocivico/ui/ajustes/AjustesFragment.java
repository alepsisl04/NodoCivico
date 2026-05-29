package com.nodocivico.ui.ajustes;

import android.os.Bundle;
import android.view.*;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.nodocivico.databinding.FragmentAjustesBinding;

/**
 * Fragment de preferencias: tema, notificaciones, filtro de estado.
 */
public class AjustesFragment extends Fragment {

    private FragmentAjustesBinding binding;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentAjustesBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        binding.btnGuardarAjustes.setOnClickListener(v ->
                Toast.makeText(requireContext(), "Preferencias guardadas", Toast.LENGTH_SHORT).show());
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
