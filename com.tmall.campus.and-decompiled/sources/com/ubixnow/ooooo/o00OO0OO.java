package com.ubixnow.ooooo;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;

/* JADX INFO: compiled from: AbstractDao.java */
/* JADX INFO: loaded from: classes8.dex */
public abstract class o00OO0OO<T> {
    private oo0O OooO00o;

    public o00OO0OO(Context context) {
        this.OooO00o = new oo0O(context, "ubixmdnow.db");
    }

    public void OooO00o() {
        this.OooO00o.close();
    }

    public SQLiteDatabase OooO0O0() {
        return this.OooO00o.getReadableDatabase();
    }

    public SQLiteDatabase OooO0OO() {
        return this.OooO00o.getWritableDatabase();
    }
}
