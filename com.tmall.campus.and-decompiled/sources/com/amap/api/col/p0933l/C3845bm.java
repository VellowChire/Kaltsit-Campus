package com.amap.api.col.p0933l;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.taobao.android.dinamicx.monitor.DXMonitorConstant;

/* JADX INFO: renamed from: com.amap.api.col.3l.bm */
/* JADX INFO: compiled from: OfflineDBCreator.java */
/* JADX INFO: loaded from: classes2.dex */
public class C3845bm implements InterfaceC3996hd {

    /* JADX INFO: renamed from: a */
    public static volatile C3845bm f6071a;

    @Override // com.amap.api.col.p0933l.InterfaceC3996hd
    /* JADX INFO: renamed from: c */
    public final int mo3560c() {
        return 2;
    }

    /* JADX INFO: renamed from: a */
    public static C3845bm m3556a() {
        if (f6071a == null) {
            synchronized (C3845bm.class) {
                try {
                    if (f6071a == null) {
                        f6071a = new C3845bm();
                    }
                } finally {
                }
            }
        }
        return f6071a;
    }

    @Override // com.amap.api.col.p0933l.InterfaceC3996hd
    /* JADX INFO: renamed from: a */
    public final void mo3557a(SQLiteDatabase sQLiteDatabase) {
        if (sQLiteDatabase == null) {
            return;
        }
        try {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS update_item (_id integer primary key autoincrement, title  TEXT, url TEXT,mAdcode TEXT,fileName TEXT,version TEXT,lLocalLength INTEGER,lRemoteLength INTEGER,localPath TEXT,mIndex INTEGER,isProvince INTEGER NOT NULL,mCompleteCode INTEGER,mCityCode TEXT,mState INTEGER,mPinyin TEXT, UNIQUE(mAdcode));");
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS update_item_file (_id integer primary key autoincrement,mAdcode TTEXT, file TEXT);");
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS update_item_download_info (_id integer primary key autoincrement,mAdcode TEXT,fileLength integer,splitter integer,startPos integer,endPos integer, UNIQUE(mAdcode));");
        } catch (Throwable th) {
            C3987gv.m4789b(th, DXMonitorConstant.DX_MONITOR_DB, "onCreate");
            th.printStackTrace();
        }
    }

    @Override // com.amap.api.col.p0933l.InterfaceC3996hd
    /* JADX INFO: renamed from: b */
    public final String mo3559b() {
        return "offlineDbV4.db";
    }

    @Override // com.amap.api.col.p0933l.InterfaceC3996hd
    /* JADX INFO: renamed from: a */
    public final void mo3558a(SQLiteDatabase sQLiteDatabase, int i) {
        if (sQLiteDatabase != null && i == 1) {
            sQLiteDatabase.execSQL("ALTER TABLE update_item ADD COLUMN mPinyin TEXT;");
            Cursor cursorQuery = sQLiteDatabase.query("update_item", null, null, null, null, null, null);
            if (cursorQuery == null) {
                sQLiteDatabase.close();
                sQLiteDatabase = null;
            }
            if (cursorQuery != null) {
                while (cursorQuery.moveToNext()) {
                    String string = cursorQuery.getString(cursorQuery.getColumnIndex("url"));
                    String strSubstring = string.substring(string.lastIndexOf("/") + 1);
                    sQLiteDatabase.execSQL("update update_item set mPinyin=? where url =?", new String[]{strSubstring.substring(0, strSubstring.lastIndexOf(".")), string});
                }
                cursorQuery.close();
            }
        }
    }
}
