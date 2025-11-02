package com.example.ema;
import android.content.Context;
import android.database.sqlite.*;
/* SQLiteOpenHelper esta hecha para facilitar la creacion, apertura y actualizacion
de la base de datos SQLite*/
public class DBHelper extends SQLiteOpenHelper {
    /*Context c: el contexto permite que la clase sepa desde qué actividad se está llamando y tenga acceso al entorno de la app
    */
    public DBHelper(Context c) { super(c, "BD_DESEOS.db", null, 1); }
    @Override
    public void onCreate(SQLiteDatabase bd) {
        bd.execSQL("CREATE TABLE deseo (id INTEGER PRIMARY KEY AUTOINCREMENT, nombre TEXT, meta TEXT, paso TEXT)");
    }
    /*Este metodo se ejecuta automaticamente cuando generamos cambios en alguna tabla y tengamos que actualizar la version.*/
    @Override
    public void onUpgrade(SQLiteDatabase bd, int anterior, int nueva) {
        bd.execSQL("DROP TABLE IF EXISTS deseo"); onCreate(bd);
    }
}
