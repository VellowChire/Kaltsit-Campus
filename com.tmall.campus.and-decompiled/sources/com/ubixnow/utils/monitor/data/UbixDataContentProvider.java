package com.ubixnow.utils.monitor.data;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.UriMatcher;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.os.SystemClock;
import com.ubixnow.ooooo.oO0O0O0o;
import com.ubixnow.ooooo.oOo0000O;
import com.ubixnow.ooooo.oOo0oooO;
import com.ubixnow.ooooo.ooOOO0Oo;

/* JADX INFO: loaded from: classes8.dex */
public class UbixDataContentProvider extends ContentProvider {
    private static final UriMatcher OooO00o = new UriMatcher(-1);
    public static long OooO0O0;
    private oO0O0O0o OooO0OO;
    private oOo0oooO OooO0Oo;

    @Override // android.content.ContentProvider
    public int bulkInsert(Uri uri, ContentValues[] contentValuesArr) {
        SQLiteDatabase sQLiteDatabase = null;
        try {
            try {
                SQLiteDatabase writableDatabase = this.OooO0OO.getWritableDatabase();
                writableDatabase.beginTransaction();
                int length = contentValuesArr.length;
                for (ContentValues contentValues : contentValuesArr) {
                    insert(uri, contentValues);
                }
                writableDatabase.setTransactionSuccessful();
                writableDatabase.endTransaction();
                return length;
            } catch (SQLiteException e) {
                oOo0000O.OooO00o(e);
                return 0;
            }
        } catch (Throwable th) {
            if (0 != 0) {
                sQLiteDatabase.endTransaction();
            }
            throw th;
        }
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        try {
            if (1 == OooO00o.match(uri)) {
                return this.OooO0Oo.OooO00o(str, strArr);
            }
            return 0;
        } catch (Exception e) {
            oOo0000O.OooO00o(e);
            return 0;
        }
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        if (contentValues != null && contentValues.size() != 0) {
            try {
                int iMatch = OooO00o.match(uri);
                if (iMatch == 1) {
                    return this.OooO0Oo.OooO0O0(uri, contentValues);
                }
                if (iMatch == 8) {
                    return this.OooO0Oo.OooO00o(uri, contentValues);
                }
                this.OooO0Oo.OooO00o(iMatch, uri, contentValues);
                return uri;
            } catch (Exception e) {
                oOo0000O.OooO00o(e);
            }
        }
        return uri;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        try {
            OooO0O0 = SystemClock.elapsedRealtime();
            Context context = getContext();
            if (context == null) {
                return true;
            }
            oO0O0O0o oo0o0o0o = new oO0O0O0o(context);
            this.OooO0OO = oo0o0o0o;
            oOo0oooO ooo0oooo = new oOo0oooO(context, oo0o0o0o);
            this.OooO0Oo = ooo0oooo;
            ooo0oooo.OooO00o(OooO00o, context.getPackageName() + ".mediation.now.UbixDataContentProvider");
            return true;
        } catch (Exception e) {
            oOo0000O.OooO00o(e);
            return true;
        }
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        try {
            int iMatch = OooO00o.match(uri);
            return iMatch == 1 ? this.OooO0Oo.OooO00o("events", strArr, str, strArr2, str2) : iMatch == 8 ? this.OooO0Oo.OooO00o(ooOOO0Oo.OooO0O0, strArr, str, strArr2, str2) : this.OooO0Oo.OooO00o(iMatch);
        } catch (Exception e) {
            oOo0000O.OooO00o(e);
            return null;
        }
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }
}
