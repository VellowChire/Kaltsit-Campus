package p007cj.mobile;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import p007cj.mobile.utils.videocache.sourcestorage.DatabaseSourceInfoStorage;

/* JADX INFO: loaded from: classes.dex */
public final class _c0 extends SQLiteOpenHelper implements _nf {

    /* JADX INFO: renamed from: _a */
    public static final String[] f437_a = {"_id", "url", "length", DatabaseSourceInfoStorage.COLUMN_MIME};

    public _c0(Context context) {
        super(context, "fw_video_cache.db", (SQLiteDatabase.CursorFactory) null, 1);
        _hx.m760_a(context);
    }

    @Override // p007cj.mobile._nf
    /* JADX INFO: renamed from: _a */
    public final _ne mo484_a(String str) throws Throwable {
        Throwable th;
        Cursor cursorQuery;
        str.getClass();
        _ne _neVar = null;
        try {
            cursorQuery = getReadableDatabase().query(DatabaseSourceInfoStorage.TABLE, f437_a, "url=?", new String[]{str}, null, null, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.moveToFirst()) {
                        _neVar = new _ne(cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("url")), cursorQuery.getString(cursorQuery.getColumnIndexOrThrow(DatabaseSourceInfoStorage.COLUMN_MIME)), cursorQuery.getLong(cursorQuery.getColumnIndexOrThrow("length")));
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
            return _neVar;
        } catch (Throwable th3) {
            th = th3;
            cursorQuery = null;
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.getClass();
        sQLiteDatabase.execSQL(DatabaseSourceInfoStorage.CREATE_SQL);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        throw new IllegalStateException("Should not be called. There is no any migration");
    }

    @Override // p007cj.mobile._nf
    /* JADX INFO: renamed from: _a */
    public final void mo485_a(String str, _ne _neVar) {
        Object[] objArr = {str, _neVar};
        for (int i = 0; i < 2; i++) {
            objArr[i].getClass();
        }
        boolean z = mo484_a(str) != null;
        ContentValues contentValues = new ContentValues();
        contentValues.put("url", _neVar.f2101_a);
        contentValues.put("length", Long.valueOf(_neVar.f2102_b));
        contentValues.put(DatabaseSourceInfoStorage.COLUMN_MIME, _neVar.f2103_c);
        if (z) {
            getWritableDatabase().update(DatabaseSourceInfoStorage.TABLE, contentValues, "url=?", new String[]{str});
        } else {
            getWritableDatabase().insert(DatabaseSourceInfoStorage.TABLE, null, contentValues);
        }
    }
}
