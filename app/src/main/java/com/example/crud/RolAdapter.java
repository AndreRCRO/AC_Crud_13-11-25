package com.example.crud;

import android.app.AlertDialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class RolAdapter extends RecyclerView.Adapter<RolAdapter.ViewHolder> {

    private Context context;
    private ArrayList<Rol> lista;
    private OnItemClickListener listener;

    public interface OnItemClickListener {
        void onEditar(Rol rol);
        void onEliminar(Rol rol);
    }

    public RolAdapter(Context context, ArrayList<Rol> lista, OnItemClickListener listener) {
        this.context = context;
        this.lista = lista;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(context).inflate(R.layout.item_rol, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Rol rol = lista.get(position);

        holder.tvNombre.setText(rol.getNombre());
        holder.tvDescripcion.setText(rol.getDescripcion());

        holder.btnEditar.setOnClickListener(v -> listener.onEditar(rol));
        holder.btnEliminar.setOnClickListener(v -> listener.onEliminar(rol));
    }

    @Override
    public int getItemCount() {
        return lista.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {

        TextView tvNombre, tvDescripcion;
        Button btnEditar, btnEliminar;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            tvNombre = itemView.findViewById(R.id.tvNombre);
            tvDescripcion = itemView.findViewById(R.id.tvDescripcion);
            btnEditar = itemView.findViewById(R.id.btnEditar);
            btnEliminar = itemView.findViewById(R.id.btnEliminar);
        }
    }
}

