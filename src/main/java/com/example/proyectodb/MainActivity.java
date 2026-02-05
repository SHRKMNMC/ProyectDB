package com.example.proyectodb;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    EditText editNombre, editTexto;
    Spinner spinner;
    TextView textViewResultado;
    Button btnCrear, btnCargar, btnBorrar;

    MyOpenHelper helper;
    SQLiteDatabase db;

    ArrayList<Comentario> listaComentarios = new ArrayList<>();
    ArrayAdapter<Comentario> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Referencias UI
        editNombre = findViewById(R.id.editTextText);
        editTexto = findViewById(R.id.editTextText2);
        spinner = findViewById(R.id.spinner1);
        textViewResultado = findViewById(R.id.textView4);

        btnCrear = findViewById(R.id.button);
        btnCargar = findViewById(R.id.button2);
        btnBorrar = findViewById(R.id.buttonBorrar);

        // BD
        helper = new MyOpenHelper(this);
        db = helper.getWritableDatabase();

        // Cargar comentarios al iniciar
        cargarComentarios();

        // Listener CREAR
        btnCrear.setOnClickListener(v -> {
            String nombre = editNombre.getText().toString();
            String texto = editTexto.getText().toString();

            if (nombre.isEmpty() || texto.isEmpty()) return;

            ContentValues values = new ContentValues();
            values.put("nombre", nombre);
            values.put("texto", texto);

            db.insert("comentarios", null, values);

            cargarComentarios(); // refrescar spinner
        });

        // Listener CARGAR
        btnCargar.setOnClickListener(v -> {
            Comentario c = (Comentario) spinner.getSelectedItem();
            if (c != null) {
                textViewResultado.setText(c.getTexto());
            }
        });

        // Listener BORRAR
        btnBorrar.setOnClickListener(v -> {
            Comentario c = (Comentario) spinner.getSelectedItem();
            if (c == null) return;

            db.delete("comentarios", "_id=?", new String[]{String.valueOf(c.getId())});

            textViewResultado.setText("");
            cargarComentarios();
        });
    }

    private void cargarComentarios() {
        listaComentarios.clear();

        Cursor cursor = db.rawQuery("SELECT _id, nombre, texto FROM comentarios", null);

        while (cursor.moveToNext()) {
            int id = cursor.getInt(0);
            String nombre = cursor.getString(1);
            String texto = cursor.getString(2);

            listaComentarios.add(new Comentario(id, nombre, texto));
        }

        cursor.close();

        adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, listaComentarios);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);
    }
}
