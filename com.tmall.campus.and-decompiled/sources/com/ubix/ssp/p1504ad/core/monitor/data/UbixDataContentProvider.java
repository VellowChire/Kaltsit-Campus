package com.ubix.ssp.p1504ad.core.monitor.data;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.UriMatcher;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import com.ubix.ssp.p1504ad.p1509e.p1520r.C23217h;
import com.ubixnow.ooooo.ooOOO0Oo;

/* JADX INFO: loaded from: classes7.dex */
public class UbixDataContentProvider extends ContentProvider {

    /* JADX INFO: renamed from: a */
    private static final UriMatcher f71697a = new UriMatcher(-1);

    /* JADX INFO: renamed from: b */
    private C23144a f71698b;

    /* JADX INFO: renamed from: c */
    private C23145b f71699c;

    @Override // android.content.ContentProvider
    public int bulkInsert(Uri uri, ContentValues[] contentValuesArr) {
        SQLiteDatabase sQLiteDatabase = null;
        try {
            try {
                SQLiteDatabase writableDatabase = this.f71698b.getWritableDatabase();
                writableDatabase.beginTransaction();
                int length = contentValuesArr.length;
                for (ContentValues contentValues : contentValuesArr) {
                    insert(uri, contentValues);
                }
                writableDatabase.setTransactionSuccessful();
                writableDatabase.endTransaction();
                return length;
            } catch (SQLiteException e) {
                C23217h.m79522a(e);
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
            if (1 == f71697a.match(uri)) {
                return this.f71699c.m78874a(str, strArr);
            }
            return 0;
        } catch (Exception e) {
            C23217h.m79522a(e);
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
                int iMatch = f71697a.match(uri);
                if (iMatch == 1) {
                    return this.f71699c.m78880b(uri, contentValues);
                }
                if (iMatch == 8) {
                    return this.f71699c.m78877a(uri, contentValues);
                }
                this.f71699c.m78878a(iMatch, uri, contentValues);
                return uri;
            } catch (Exception e) {
                C23217h.m79522a(e);
            }
        }
        return uri;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        try {
            Context context = getContext();
            if (context == null) {
                return true;
            }
            C23144a c23144a = new C23144a(context);
            this.f71698b = c23144a;
            C23145b c23145b = new C23145b(context, c23144a);
            this.f71699c = c23145b;
            c23145b.m78879a(f71697a, context.getPackageName() + ".UbixDataContentProvider");
            return true;
        } catch (Exception e) {
            C23217h.m79522a(e);
            return true;
        }
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        try {
            int iMatch = f71697a.match(uri);
            return iMatch == 1 ? this.f71699c.m78876a("events", strArr, str, strArr2, str2) : iMatch == 8 ? this.f71699c.m78876a(ooOOO0Oo.OooO0O0, strArr, str, strArr2, str2) : this.f71699c.m78875a(iMatch);
        } catch (Exception e) {
            C23217h.m79522a(e);
            return null;
        }
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }
}
