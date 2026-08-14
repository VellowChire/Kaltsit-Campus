package com.ubixnow.ooooo;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

/* JADX INFO: compiled from: UbixDataDBHelper.java */
/* JADX INFO: loaded from: classes8.dex */
public class oO0O0O0o extends SQLiteOpenHelper {
    private static final String OooO00o = "----.SQLiteOpenHelper";
    private static final String OooO0O0 = String.format("CREATE TABLE %s (_id INTEGER PRIMARY KEY AUTOINCREMENT, %s TEXT NOT NULL, %s INTEGER NOT NULL);", "events", "data", ooOOO0Oo.OooOo0);
    private static final String OooO0OO = String.format("CREATE INDEX IF NOT EXISTS time_idx ON %s (%s);", "events", ooOOO0Oo.OooOo0);
    private static final String OooO0Oo = String.format("CREATE TABLE %s (%s TEXT PRIMARY KEY, %s INTEGER)", ooOOO0Oo.OooO0O0, ooOOO0Oo.OooO0Oo, "result");

    public oO0O0O0o(Context context) {
        super(context, ooOOO0Oo.OooO0o, (SQLiteDatabase.CursorFactory) null, 1);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        oOo0000O.OooO0O0(OooO00o, "Creating a new UbixDataDBHelper Analytics DB");
        sQLiteDatabase.execSQL(OooO0O0);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
    }
}
