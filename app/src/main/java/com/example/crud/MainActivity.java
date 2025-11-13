package com.example.crud;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    EditText etNombre, etDescripcion;
    Button btnGuardar;
    RecyclerView rvRoles;

    DBHelper db;
    RolAdapter adapter;
    ArrayList<Rol> listaRoles;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etNombre = findViewById(R.id.etNombre);
        etDescripcion = findViewById(R.id.etDescripcion);
        btnGuardar = findViewById(R.id.btnGuardar);
        rvRoles = findViewById(R.id.rvRoles);

        db = new DBHelper(this);
        rvRoles.setLayoutManager(new LinearLayoutManager(this));

        cargarRoles();

        btnGuardar.setOnClickListener(v -> {
            String nombre = etNombre.getText().toString();
            String descripcion = etDescripcion.getText().toString();

            if (nombre.isEmpty() || descripcion.isEmpty()) {
                Toast.makeText(this, "Complete todos los campos", Toast.LENGTH_SHORT).show();
                return;
            }

            db.insertarRol(nombre, descripcion);

            etNombre.setText("");
            etDescripcion.setText("");

            cargarRoles();
        });
    }

    private void cargarRoles() {
        listaRoles = db.obtenerRoles();

        adapter = new RolAdapter(this, listaRoles, new RolAdapter.OnItemClickListener() {

            @Override
            public void onEditar(Rol rol) {
                mostrarDialogoEditar(rol);
            }

            @Override
            public void onEliminar(Rol rol) {
                mostrarDialogoEliminar(rol);
            }
        });

        rvRoles.setAdapter(adapter);
    }

    private void mostrarDialogoEditar(Rol rol) {

        AlertDialog.Builder dialog = new AlertDialog.Builder(this);
        dialog.setTitle("Editar Rol");

        View vista = getLayoutInflater().inflate(R.layout.editar_rol, null);
        dialog.setView(vista);

        EditText etNombre = vista.findViewById(R.id.etEditarNombre);
        EditText etDescripcion = vista.findViewById(R.id.etEditarDescripcion);

        etNombre.setText(rol.getNombre());
        etDescripcion.setText(rol.getDescripcion());

        dialog.setPositiveButton("Guardar", (d, w) -> {
            db.actualizarRol(
                    rol.getId(),
                    etNombre.getText().toString(),
                    etDescripcion.getText().toString()
            );
            cargarRoles();
        });

        dialog.setNegativeButton("Cancelar", null);

        dialog.show();
    }

    private void mostrarDialogoEliminar(Rol rol) {

        AlertDialog.Builder dialog = new AlertDialog.Builder(this);
        dialog.setTitle("Eliminar Rol");

        View vista = getLayoutInflater().inflate(R.layout.eliminar_rol, null);
        dialog.setView(vista);

        TextView mensaje = vista.findViewById(R.id.tvMensajeEliminar);
        mensaje.setText("¿Seguro que quieres eliminar el rol: " + rol.getNombre() + "?");

        dialog.setPositiveButton("Eliminar", (d, w) -> {
            db.eliminarRol(rol.getId());
            cargarRoles();
        });

        dialog.setNegativeButton("Cancelar", null);
        dialog.show();
    }
}