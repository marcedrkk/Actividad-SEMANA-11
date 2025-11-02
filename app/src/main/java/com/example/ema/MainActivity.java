package com.example.ema;
import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.*;

public class MainActivity extends AppCompatActivity {
    EditText campoNombre, campoMeta, campoPaso;
    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_main);
        campoNombre = findViewById(R.id.editNombre);
        campoMeta = findViewById(R.id.editMeta);
        campoPaso = findViewById(R.id.editPaso);
        findViewById(R.id.btnGuardar).setOnClickListener(v -> guardar());
        findViewById(R.id.btnVer).setOnClickListener(v -> startActivity(new Intent(this, Ver.class)));
        overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
    }
    /*Este metodo se encarga de generar el evento "guardar"*/
    void guardar() {
        String nombre = campoNombre.getText().toString().trim(),
                meta = campoMeta.getText().toString().trim(),
                paso = campoPaso.getText().toString().trim();

        if (nombre.isEmpty() || meta.isEmpty() || paso.isEmpty()) {
            Toast.makeText(this, "Completa todos los campos.", Toast.LENGTH_SHORT).show(); return;
        }
        try (SQLiteDatabase bd = new DBHelper(this).getWritableDatabase()) {
            bd.execSQL("INSERT INTO deseo (nombre, meta, paso) VALUES (?, ?, ?)", new Object[]{nombre, meta, paso});
            Toast.makeText(this, "Deseo guardado.", Toast.LENGTH_SHORT).show();
            campoNombre.setText(""); campoMeta.setText(""); campoPaso.setText(""); campoNombre.requestFocus();
        } catch (Exception e) {
            Toast.makeText(this, "Error: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }
}
