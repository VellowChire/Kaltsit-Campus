package com.ubix.ssp.p1504ad.p1509e.p1510n.p1512h;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23329t;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.n.h.b */
/* JADX INFO: loaded from: classes7.dex */
public class C23192b extends SQLiteOpenHelper {
    public C23192b(Context context) {
        super(context, "UbixDownload.db", (SQLiteDatabase.CursorFactory) null, 10000);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        C23329t.m80217b("DbOpenHelper", "onCreate() -> info=create table if not exists t_ubixad_download_info(id varchar(500),downloadUrl varchar(100),filePath varchar(100),size integer,downloadLocation integer,downloadStatus integer)");
        sQLiteDatabase.execSQL("create table if not exists t_ubixad_download_info(id varchar(500),downloadUrl varchar(100),filePath varchar(100),size integer,downloadLocation integer,downloadStatus integer)");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        sQLiteDatabase.execSQL("drop table if exists t_ubixad_download_info");
        onCreate(sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        sQLiteDatabase.execSQL("drop table if exists t_ubixad_download_info");
        onCreate(sQLiteDatabase);
    }
}
