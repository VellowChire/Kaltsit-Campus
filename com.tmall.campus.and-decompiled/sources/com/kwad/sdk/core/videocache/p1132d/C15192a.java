package com.kwad.sdk.core.videocache.p1132d;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.kwad.sdk.core.videocache.C15205n;
import com.kwad.sdk.crash.utils.C15320b;
import com.kwad.sdk.utils.C15571az;
import p007cj.mobile.utils.videocache.sourcestorage.DatabaseSourceInfoStorage;

/* JADX INFO: renamed from: com.kwad.sdk.core.videocache.d.a */
/* JADX INFO: loaded from: classes5.dex */
final class C15192a extends SQLiteOpenHelper implements InterfaceC15194c {
    private static final String[] baH = {"_id", "url", "length", DatabaseSourceInfoStorage.COLUMN_MIME};

    public C15192a(Context context) {
        super(context, "AndroidVideoCache.db", (SQLiteDatabase.CursorFactory) null, 1);
        C15571az.checkNotNull(context);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        C15571az.checkNotNull(sQLiteDatabase);
        sQLiteDatabase.execSQL(DatabaseSourceInfoStorage.CREATE_SQL);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        throw new IllegalStateException("Should not be called. There is no any migration");
    }

    @Override // com.kwad.sdk.core.videocache.p1132d.InterfaceC15194c
    /* JADX INFO: renamed from: fG */
    public final C15205n mo69358fG(String str) throws Throwable {
        Throwable th;
        Cursor cursorQuery;
        C15571az.m71064hY(str);
        C15205n c15205nM69356h = null;
        try {
            cursorQuery = getReadableDatabase().query(DatabaseSourceInfoStorage.TABLE, baH, "url=?", new String[]{str}, null, null, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.moveToFirst()) {
                        c15205nM69356h = m69356h(cursorQuery);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    C15320b.closeQuietly(cursorQuery);
                    throw th;
                }
            }
            C15320b.closeQuietly(cursorQuery);
            return c15205nM69356h;
        } catch (Throwable th3) {
            th = th3;
            cursorQuery = null;
        }
    }

    @Override // com.kwad.sdk.core.videocache.p1132d.InterfaceC15194c
    /* JADX INFO: renamed from: a */
    public final void mo69357a(String str, C15205n c15205n) {
        C15571az.m71062d(str, c15205n);
        boolean z = mo69358fG(str) != null;
        ContentValues contentValuesM69355a = m69355a(c15205n);
        if (z) {
            getWritableDatabase().update(DatabaseSourceInfoStorage.TABLE, contentValuesM69355a, "url=?", new String[]{str});
        } else {
            getWritableDatabase().insert(DatabaseSourceInfoStorage.TABLE, null, contentValuesM69355a);
        }
    }

    /* JADX INFO: renamed from: h */
    private static C15205n m69356h(Cursor cursor) {
        return new C15205n(cursor.getString(cursor.getColumnIndexOrThrow("url")), cursor.getLong(cursor.getColumnIndexOrThrow("length")), cursor.getString(cursor.getColumnIndexOrThrow(DatabaseSourceInfoStorage.COLUMN_MIME)));
    }

    /* JADX INFO: renamed from: a */
    private static ContentValues m69355a(C15205n c15205n) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("url", c15205n.url);
        contentValues.put("length", Long.valueOf(c15205n.baB));
        contentValues.put(DatabaseSourceInfoStorage.COLUMN_MIME, c15205n.baC);
        return contentValues;
    }
}
