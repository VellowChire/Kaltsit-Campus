package com.beizi.fusion;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

/* JADX INFO: renamed from: com.beizi.fusion.z1 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6804z1 extends SQLiteOpenHelper {

    /* JADX INFO: renamed from: a */
    private static volatile C6804z1 f27899a;

    private C6804z1(Context context) {
        super(context, "beizi_ad.db", (SQLiteDatabase.CursorFactory) null, 2);
    }

    /* JADX INFO: renamed from: a */
    public static C6804z1 m26238a(Context context) {
        if (f27899a == null) {
            synchronized (C6804z1.class) {
                try {
                    if (f27899a == null) {
                        f27899a = new C6804z1(context.getApplicationContext());
                    }
                } finally {
                }
            }
        }
        return f27899a;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        if (i2 > i) {
            Cursor cursorQuery = null;
            try {
                cursorQuery = sQLiteDatabase.query("Sqlite_master", new String[]{"name"}, "type=?", new String[]{"table"}, null, null, null);
                while (cursorQuery.moveToNext()) {
                    String string = cursorQuery.getString(0);
                    if (string != null && string.startsWith("T_")) {
                        AbstractC6396mh.m23009b("BeiZis", "before alter table ");
                        sQLiteDatabase.execSQL("alter table " + string + " add column space_id");
                    }
                }
                cursorQuery.close();
            } catch (Exception unused) {
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            } catch (Throwable th) {
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                throw th;
            }
        }
    }
}
