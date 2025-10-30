package com.example.ema;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import java.util.*;

public class Ver extends AppCompatActivity {
    ListView lista;
    ArrayList<String> texto = new ArrayList<>();
    ArrayList<Deseo> deseos = new ArrayList<>();

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_ver);

        lista = findViewById(R.id.lista);
        lista.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, texto));
        findViewById(R.id.btnMain).setOnClickListener(v -> startActivity(new Intent(this, MainActivity.class)));

        try (SQLiteDatabase bd = new DBHelper(this).getReadableDatabase();
             Cursor c = bd.rawQuery("SELECT * FROM deseo", null)) {

            if (c.moveToFirst()) {
                int id = c.getColumnIndexOrThrow("id"), nom = c.getColumnIndexOrThrow("nombre"),
                        meta = c.getColumnIndexOrThrow("meta"), paso = c.getColumnIndexOrThrow("paso");

                do {
                    Deseo d = new Deseo();
                    d.id = c.getString(id); d.nombre = c.getString(nom);
                    d.meta = c.getString(meta); d.paso = c.getString(paso);
                    deseos.add(d);
                    texto.add("la persona: " + d.nombre + "\nsu sueño: " + d.meta + "\nprimer paso: " + d.paso);
                } while (c.moveToNext());
            }
        }
        lista.setOnItemClickListener((a, v, pos, i) -> {
            Deseo d = deseos.get(pos);
            Intent ir = new Intent(this, Editar.class);
            ir.putExtra("id", d.id); ir.putExtra("nombre", d.nombre);
            ir.putExtra("meta", d.meta); ir.putExtra("paso", d.paso);
            startActivity(ir);
        });
    }
}
