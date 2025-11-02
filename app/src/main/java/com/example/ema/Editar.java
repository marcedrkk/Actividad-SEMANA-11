package com.example.ema;
import android.content.Intent;
import android.database.sqlite.*;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class Editar extends AppCompatActivity {
    /*se definen variables de entrada */
    EditText campoNombre, campoMeta, campoPaso, campoId;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_editar);
/*asignamos por id, cada uno de los editText hacia las variables de entrada*/
        campoNombre = findViewById(R.id.txtNombre);
        campoMeta = findViewById(R.id.txtMeta);
        campoPaso = findViewById(R.id.txtPaso);
        campoId = findViewById(R.id.txtId);
/*recibimos los datos desde "Ver.java" mediante putExtra y se rellenan los editText con los datos
del deseo seleccionado*/
        Intent datos = getIntent();
        campoId.setText(datos.getStringExtra("id"));
        campoNombre.setText(datos.getStringExtra("nombre"));
        campoMeta.setText(datos.getStringExtra("meta"));
        campoPaso.setText(datos.getStringExtra("paso"));
        findViewById(R.id.btnEditar).setOnClickListener(v -> editar());
        findViewById(R.id.btnEliminar).setOnClickListener(v -> eliminar());
        findViewById(R.id.btnVerVolver).setOnClickListener(v -> startActivity(new Intent(this, Ver.class)));
    }
/*el texto que ha sido ingresado en cada editText y que ha sido asignadoa las variables,
se lo pasamos a las columnas de la tabla "deseo" para trabajar esos datos*/
    void editar() {
        String id = campoId.getText().toString().trim(),
                nombre = campoNombre.getText().toString().trim(),
                meta = campoMeta.getText().toString().trim(),
                paso = campoPaso.getText().toString().trim();

        if (id.isEmpty() || nombre.isEmpty() || meta.isEmpty() || paso.isEmpty()) {
            Toast.makeText(this, "Completa todos los campos.", Toast.LENGTH_SHORT).show(); return;
        }
/*habilitamos los permisos de escritura para la base de datos*/
        try (SQLiteDatabase bd = new DBHelper(this).getWritableDatabase()) {
            SQLiteStatement sql = bd.compileStatement("UPDATE deseo SET nombre = ?, meta = ?, paso = ? WHERE id = ?");
            sql.bindString(1, nombre); sql.bindString(2, meta); sql.bindString(3, paso); sql.bindLong(4, Long.parseLong(id));
            sql.executeUpdateDelete();
            Toast.makeText(this, "Actualizado.", Toast.LENGTH_SHORT).show();
        } catch (Exception e) {
            Toast.makeText(this, "Error: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }
/*Primero, obtenemos el id del deseo a eliminar*/
    void eliminar() {
        String id = campoId.getText().toString().trim();
/*generamos una nueva consulta pero esta vez una para eliminar alguna fila entera de datos, esto claro
gracias a su id*/
        try (SQLiteDatabase bd = new DBHelper(this).getWritableDatabase()) {
            SQLiteStatement sql = bd.compileStatement("DELETE FROM deseo WHERE id = ?");
            sql.bindLong(1, Long.parseLong(id));
            sql.executeUpdateDelete();
            Toast.makeText(this, "Eliminado.", Toast.LENGTH_SHORT).show();
            startActivity(new Intent(this, Ver.class)); finish();
        } catch (Exception e) {
            Toast.makeText(this, "Error: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }
}
