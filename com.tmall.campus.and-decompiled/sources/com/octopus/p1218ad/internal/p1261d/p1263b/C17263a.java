package com.octopus.p1218ad.internal.p1261d.p1263b;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.octopus.p1218ad.internal.p1261d.C17278n;
import com.octopus.p1218ad.internal.p1261d.C17283s;
import p007cj.mobile.utils.videocache.sourcestorage.DatabaseSourceInfoStorage;

/* JADX INFO: renamed from: com.octopus.ad.internal.d.b.a */
/* JADX INFO: compiled from: DatabaseSourceInfoStorage.java */
/* JADX INFO: loaded from: classes6.dex */
class C17263a extends SQLiteOpenHelper implements InterfaceC17265c {

    /* JADX INFO: renamed from: a */
    private static final String[] f63821a = {"_id", "url", "length", DatabaseSourceInfoStorage.COLUMN_MIME};

    public C17263a(Context context) {
        super(context, "AndroidVideoCache.db", (SQLiteDatabase.CursorFactory) null, 1);
        C17278n.m75292a(context);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        C17278n.m75292a(sQLiteDatabase);
        sQLiteDatabase.execSQL(DatabaseSourceInfoStorage.CREATE_SQL);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        throw new IllegalStateException("Should not be called. There is no any migration");
    }

    @Override // com.octopus.p1218ad.internal.p1261d.p1263b.InterfaceC17265c
    /* JADX INFO: renamed from: a */
    public C17283s mo75225a(String str) throws Throwable {
        Throwable th;
        Cursor cursorQuery;
        C17278n.m75292a(str);
        C17283s c17283sM75224a = null;
        try {
            cursorQuery = getReadableDatabase().query(DatabaseSourceInfoStorage.TABLE, f63821a, "url=?", new String[]{str}, null, null, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.moveToFirst()) {
                        c17283sM75224a = m75224a(cursorQuery);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    throw th;
                }
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return c17283sM75224a;
        } catch (Throwable th3) {
            th = th3;
            cursorQuery = null;
        }
    }

    @Override // com.octopus.p1218ad.internal.p1261d.p1263b.InterfaceC17265c
    /* JADX INFO: renamed from: a */
    public void mo75226a(String str, C17283s c17283s) {
        C17278n.m75296a(str, c17283s);
        boolean z = mo75225a(str) != null;
        ContentValues contentValuesM75223a = m75223a(c17283s);
        if (z) {
            getWritableDatabase().update(DatabaseSourceInfoStorage.TABLE, contentValuesM75223a, "url=?", new String[]{str});
        } else {
            getWritableDatabase().insert(DatabaseSourceInfoStorage.TABLE, null, contentValuesM75223a);
        }
    }

    /* JADX INFO: renamed from: a */
    private C17283s m75224a(Cursor cursor) {
        return new C17283s(cursor.getString(cursor.getColumnIndexOrThrow("url")), cursor.getLong(cursor.getColumnIndexOrThrow("length")), cursor.getString(cursor.getColumnIndexOrThrow(DatabaseSourceInfoStorage.COLUMN_MIME)));
    }

    /* JADX INFO: renamed from: a */
    private ContentValues m75223a(C17283s c17283s) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("url", c17283s.f63883a);
        contentValues.put("length", Long.valueOf(c17283s.f63884b));
        contentValues.put(DatabaseSourceInfoStorage.COLUMN_MIME, c17283s.f63885c);
        return contentValues;
    }
}
