package com.ubix.ssp.p1504ad.core.monitor.data;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.ubix.ssp.p1504ad.p1509e.p1520r.C23217h;
import com.ubixnow.ooooo.ooOOO0Oo;

/* JADX INFO: renamed from: com.ubix.ssp.ad.core.monitor.data.a */
/* JADX INFO: loaded from: classes7.dex */
public class C23144a extends SQLiteOpenHelper {

    /* JADX INFO: renamed from: a */
    private static final String f71700a = String.format("CREATE TABLE %s (_id INTEGER PRIMARY KEY AUTOINCREMENT, %s TEXT NOT NULL, %s INTEGER NOT NULL);", "events", "data", ooOOO0Oo.OooOo0);

    /* JADX INFO: renamed from: b */
    private static final String f71701b = String.format("CREATE INDEX IF NOT EXISTS time_idx ON %s (%s);", "events", ooOOO0Oo.OooOo0);

    /* JADX INFO: renamed from: c */
    private static final String f71702c = String.format("CREATE TABLE %s (%s TEXT PRIMARY KEY, %s INTEGER)", ooOOO0Oo.OooO0O0, ooOOO0Oo.OooO0Oo, "result");

    public C23144a(Context context) {
        super(context, "ubix_sdk", (SQLiteDatabase.CursorFactory) null, 1);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        C23217h.m79527b("----.SQLiteOpenHelper", "Creating a new UbixDataDBHelper Analytics DB");
        sQLiteDatabase.execSQL(f71700a);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
    }
}
