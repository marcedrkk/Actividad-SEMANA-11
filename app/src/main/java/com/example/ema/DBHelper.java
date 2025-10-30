package com.example.ema;
import android.content.Context;
import android.database.sqlite.*;

public class DBHelper extends SQLiteOpenHelper {
    public DBHelper(Context c) { super(c, "BD_DESEOS.db", null, 1); }

    @Override
    public void onCreate(SQLiteDatabase bd) {
        bd.execSQL("CREATE TABLE deseo (id INTEGER PRIMARY KEY AUTOINCREMENT, nombre TEXT, meta TEXT, paso TEXT)");
    }
    @Override
    public void onUpgrade(SQLiteDatabase bd, int anterior, int nueva) {
        bd.execSQL("DROP TABLE IF EXISTS deseo"); onCreate(bd);
    }
}
