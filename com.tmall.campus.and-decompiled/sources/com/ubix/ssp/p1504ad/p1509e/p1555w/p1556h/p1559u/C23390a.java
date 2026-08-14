package com.ubix.ssp.p1504ad.p1509e.p1555w.p1556h.p1559u;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.ubix.ssp.p1504ad.p1509e.p1555w.p1556h.C23373l;
import com.ubix.ssp.p1504ad.p1509e.p1555w.p1556h.C23378q;
import p007cj.mobile.utils.videocache.sourcestorage.DatabaseSourceInfoStorage;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.w.h.u.a */
/* JADX INFO: loaded from: classes7.dex */
class C23390a extends SQLiteOpenHelper implements InterfaceC23392c {

    /* JADX INFO: renamed from: a */
    private static final String[] f73257a = {"_id", "url", "length", DatabaseSourceInfoStorage.COLUMN_MIME};

    public C23390a(Context context) {
        super(context, "AndroidVideoCache.db", (SQLiteDatabase.CursorFactory) null, 1);
        C23373l.m80458a(context);
    }

    /* JADX INFO: renamed from: a */
    private ContentValues m80503a(C23378q c23378q) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("url", c23378q.f73247a);
        contentValues.put("length", Long.valueOf(c23378q.f73248b));
        contentValues.put(DatabaseSourceInfoStorage.COLUMN_MIME, c23378q.f73249c);
        return contentValues;
    }

    /* JADX INFO: renamed from: a */
    private C23378q m80504a(Cursor cursor) {
        return new C23378q(cursor.getString(cursor.getColumnIndexOrThrow("url")), cursor.getLong(cursor.getColumnIndexOrThrow("length")), cursor.getString(cursor.getColumnIndexOrThrow(DatabaseSourceInfoStorage.COLUMN_MIME)));
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1555w.p1556h.p1559u.InterfaceC23392c
    /* JADX INFO: renamed from: a */
    public C23378q mo80505a(String str) throws Throwable {
        Throwable th;
        Cursor cursorQuery;
        C23373l.m80458a(str);
        C23378q c23378qM80504a = null;
        try {
            cursorQuery = getReadableDatabase().query(DatabaseSourceInfoStorage.TABLE, f73257a, "url=?", new String[]{str}, null, null, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.moveToFirst()) {
                        c23378qM80504a = m80504a(cursorQuery);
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
            return c23378qM80504a;
        } catch (Throwable th3) {
            th = th3;
            cursorQuery = null;
        }
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1555w.p1556h.p1559u.InterfaceC23392c
    /* JADX INFO: renamed from: a */
    public void mo80506a(String str, C23378q c23378q) {
        C23373l.m80462a(str, c23378q);
        boolean z = mo80505a(str) != null;
        ContentValues contentValuesM80503a = m80503a(c23378q);
        if (z) {
            getWritableDatabase().update(DatabaseSourceInfoStorage.TABLE, contentValuesM80503a, "url=?", new String[]{str});
        } else {
            getWritableDatabase().insert(DatabaseSourceInfoStorage.TABLE, null, contentValuesM80503a);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        C23373l.m80458a(sQLiteDatabase);
        sQLiteDatabase.execSQL(DatabaseSourceInfoStorage.CREATE_SQL);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        throw new IllegalStateException("Should not be called. There is no any migration");
    }
}
