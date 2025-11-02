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
    /*la siguiente linea se encarga de mostrar los textos en cada fila del ListView*/
    ArrayList<String> texto = new ArrayList<>();
    ArrayList<Deseo> deseos = new ArrayList<>();
    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_ver);
        lista = findViewById(R.id.lista);
        /*se le asigna un adaptador que mostrara los textos guardados en el arreglp "text"*/
        lista.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, texto));
        findViewById(R.id.btnMain).setOnClickListener(v -> startActivity(new Intent(this, MainActivity.class)));
        try (SQLiteDatabase bd = new DBHelper(this).getReadableDatabase();
             Cursor c = bd.rawQuery("SELECT * FROM deseo", null)) {
        /*aqui se verifican los resultados de los primeros datos obtenidos de la tabla deseo gracias a la consulta
        y si hay resultados, se recorren*/
            if (c.moveToFirst()) {
                int id = c.getColumnIndexOrThrow("id"), nom = c.getColumnIndexOrThrow("nombre"),
                        meta = c.getColumnIndexOrThrow("meta"), paso = c.getColumnIndexOrThrow("paso");
        /*se crea un objeto "Deseo" con cada uno de los datos obtenidos  (id, nombre, paso y meta)*/
                do {
                    Deseo d = new Deseo();
                    d.id = c.getString(id); d.nombre = c.getString(nom);
                    d.meta = c.getString(meta); d.paso = c.getString(paso);
                    deseos.add(d);
                    texto.add("la persona: " + d.nombre + "\nsu sueño: " + d.meta + "\nprimer paso: " + d.paso);
                    /*con moveToNext iteramos sobre los resultados obtenidos para asi segun se consiguen esos datos.*/
                } while (c.moveToNext());
            }
        }
        /*aqui manejamos el evento de presionar un elemento "Deseo" en "Ver.java" y gracias a putExtra mandamos esos datos
        a Editar.java (putExtra se usa para enviar datos entre actividades)*/
        lista.setOnItemClickListener((a, v, pos, i) -> {
            Deseo d = deseos.get(pos);
            Intent ir = new Intent(this, Editar.class);
            ir.putExtra("id", d.id); ir.putExtra("nombre", d.nombre);
            ir.putExtra("meta", d.meta); ir.putExtra("paso", d.paso);
            startActivity(ir);
        });
    }
}
