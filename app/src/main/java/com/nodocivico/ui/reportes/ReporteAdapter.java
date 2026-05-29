package com.nodocivico.ui.reportes;

import android.graphics.Color;
import android.view.*;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;

import com.nodocivico.data.model.Reporte;
import com.nodocivico.databinding.ItemReporteBinding;

public class ReporteAdapter extends ListAdapter<Reporte, ReporteAdapter.ViewHolder> {

    public interface OnItemClick { void onClick(Reporte r); }
    private final OnItemClick listener;

    public ReporteAdapter(OnItemClick listener) {
        super(DIFF);
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemReporteBinding b = ItemReporteBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false);
        return new ViewHolder(b);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        holder.bind(getItem(position), listener);
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        private final ItemReporteBinding b;

        ViewHolder(ItemReporteBinding b) {
            super(b.getRoot());
            this.b = b;
        }

        void bind(Reporte r, OnItemClick listener) {
            b.tvTitulo.setText(r.titulo);
            b.tvMeta.setText(r.categoria + " · " + r.prioridad + " · " + r.fecha);
            b.tvIcono.setText(r.titulo.substring(0, 1).toUpperCase());
            b.tvEstado.setText(r.estado);

            switch (r.estado) {
                case "Abierto":
                    b.tvEstado.setBackgroundColor(Color.parseColor("#1A2563EB"));
                    b.tvEstado.setTextColor(Color.parseColor("#0f4bd8"));
                    break;
                case "En proceso":
                    b.tvEstado.setBackgroundColor(Color.parseColor("#29F59E0B"));
                    b.tvEstado.setTextColor(Color.parseColor("#a16207"));
                    break;
                case "Cerrado":
                    b.tvEstado.setBackgroundColor(Color.parseColor("#2416a34a"));
                    b.tvEstado.setTextColor(Color.parseColor("#16a34a"));
                    break;
            }

            b.getRoot().setOnClickListener(v -> listener.onClick(r));
        }
    }

    private static final DiffUtil.ItemCallback<Reporte> DIFF = new DiffUtil.ItemCallback<>() {
        @Override public boolean areItemsTheSame(@NonNull Reporte a, @NonNull Reporte b) { return a.id == b.id; }
        @Override public boolean areContentsTheSame(@NonNull Reporte a, @NonNull Reporte b) {
            return a.estado.equals(b.estado) && a.sincronizado == b.sincronizado;
        }
    };
}
