package com.ubixnow.ooooo;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

/* JADX INFO: compiled from: DBHelper.java */
/* JADX INFO: loaded from: classes8.dex */
public class oo0O extends SQLiteOpenHelper {
    private static final int OooO00o = 1;

    public oo0O(Context context, String str) {
        super(context, str, (SQLiteDatabase.CursorFactory) null, 1);
    }

    private void OooO00o(SQLiteDatabase sQLiteDatabase) {
        o00OOO0O.OooO00o(sQLiteDatabase);
        o00OOO00.OooO00o(sQLiteDatabase);
    }

    private void OooO0O0(SQLiteDatabase sQLiteDatabase) {
        o00OOO0O.OooO0O0(sQLiteDatabase);
        o00OOO00.OooO0O0(sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        OooO00o(sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        OooO0O0(sQLiteDatabase);
        OooO00o(sQLiteDatabase);
    }
}
