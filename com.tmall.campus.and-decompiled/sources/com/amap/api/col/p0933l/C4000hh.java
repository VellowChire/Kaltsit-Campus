package com.amap.api.col.p0933l;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

/* JADX INFO: renamed from: com.amap.api.col.3l.hh */
/* JADX INFO: compiled from: DB.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4000hh extends SQLiteOpenHelper {

    /* JADX INFO: renamed from: a */
    public InterfaceC3996hd f7195a;

    public C4000hh(Context context, String str, int i, InterfaceC3996hd interfaceC3996hd) {
        super(context, str, (SQLiteDatabase.CursorFactory) null, i);
        this.f7195a = interfaceC3996hd;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        this.f7195a.mo3557a(sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        this.f7195a.mo3558a(sQLiteDatabase, i);
    }
}
