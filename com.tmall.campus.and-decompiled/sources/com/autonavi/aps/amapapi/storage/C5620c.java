package com.autonavi.aps.amapapi.storage;

import android.database.sqlite.SQLiteDatabase;
import com.amap.api.col.p0933l.InterfaceC3996hd;
import com.autonavi.aps.amapapi.utils.C5628b;

/* JADX INFO: renamed from: com.autonavi.aps.amapapi.storage.c */
/* JADX INFO: compiled from: SdCardDbCreator.java */
/* JADX INFO: loaded from: classes2.dex */
public class C5620c implements InterfaceC3996hd {
    @Override // com.amap.api.col.p0933l.InterfaceC3996hd
    /* JADX INFO: renamed from: a */
    public final void mo3558a(SQLiteDatabase sQLiteDatabase, int i) {
    }

    @Override // com.amap.api.col.p0933l.InterfaceC3996hd
    /* JADX INFO: renamed from: c */
    public final int mo3560c() {
        return 1;
    }

    @Override // com.amap.api.col.p0933l.InterfaceC3996hd
    /* JADX INFO: renamed from: b */
    public final String mo3559b() {
        return "alsn20170807.db";
    }

    @Override // com.amap.api.col.p0933l.InterfaceC3996hd
    /* JADX INFO: renamed from: a */
    public final void mo3557a(SQLiteDatabase sQLiteDatabase) {
        try {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS c (_id integer primary key autoincrement, a2 varchar(100), a4 varchar(2000), a3 LONG );");
        } catch (Throwable th) {
            C5628b.m17647a(th, "SdCardDbCreator", "onCreate");
        }
    }
}
