package com.ubix.ssp.p1504ad.core.monitor.data;

import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.content.UriMatcher;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.net.Uri;
import com.ubix.ssp.p1504ad.p1509e.p1520r.C23217h;
import com.ubixnow.ooooo.ooOOO0Oo;

/* JADX INFO: renamed from: com.ubix.ssp.ad.core.monitor.data.b */
/* JADX INFO: loaded from: classes7.dex */
public class C23145b {

    /* JADX INFO: renamed from: a */
    private ContentResolver f71703a;

    /* JADX INFO: renamed from: b */
    private SQLiteOpenHelper f71704b;

    /* JADX INFO: renamed from: c */
    private Context f71705c;

    /* JADX INFO: renamed from: d */
    private boolean f71706d = true;

    /* JADX INFO: renamed from: e */
    private boolean f71707e = true;

    /* JADX INFO: renamed from: f */
    private int f71708f = 0;

    /* JADX INFO: renamed from: g */
    private int f71709g = 30000;

    public C23145b(Context context, SQLiteOpenHelper sQLiteOpenHelper) {
        try {
            this.f71704b = sQLiteOpenHelper;
            this.f71705c = context;
            this.f71703a = context.getContentResolver();
        } catch (Exception e) {
            C23217h.m79522a(e);
        }
    }

    /* JADX INFO: renamed from: a */
    private SQLiteDatabase m78872a() {
        try {
            if (!m78873b()) {
                this.f71704b.close();
                this.f71706d = true;
            }
            return this.f71704b.getWritableDatabase();
        } catch (SQLiteException e) {
            C23217h.m79522a(e);
            this.f71706d = false;
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    private boolean m78873b() {
        return this.f71705c.getDatabasePath("ubix_sdk").exists();
    }

    /* JADX INFO: renamed from: a */
    public int m78874a(String str, String[] strArr) {
        if (!this.f71706d) {
            return 0;
        }
        try {
            SQLiteDatabase sQLiteDatabaseM78872a = m78872a();
            if (sQLiteDatabaseM78872a != null) {
                return sQLiteDatabaseM78872a.delete("events", str, strArr);
            }
        } catch (SQLiteException e) {
            this.f71706d = false;
            C23217h.m79522a(e);
        }
        return 0;
    }

    /* JADX INFO: renamed from: a */
    public Cursor m78875a(int i) {
        Integer numValueOf;
        String str;
        try {
            if (i == 2) {
                numValueOf = Integer.valueOf(this.f71708f);
                str = ooOOO0Oo.OooO0oo;
            } else if (i == 6) {
                numValueOf = Integer.valueOf(this.f71709g);
                str = ooOOO0Oo.OooOOO;
            } else if (i != 10) {
                numValueOf = null;
                str = null;
            } else {
                numValueOf = Integer.valueOf(this.f71707e ? 1 : 0);
                str = ooOOO0Oo.OooOOO0;
            }
            MatrixCursor matrixCursor = new MatrixCursor(new String[]{str});
            matrixCursor.addRow(new Object[]{numValueOf});
            return matrixCursor;
        } catch (Exception e) {
            C23217h.m79522a(e);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public Cursor m78876a(String str, String[] strArr, String str2, String[] strArr2, String str3) {
        if (!this.f71706d) {
            return null;
        }
        try {
            SQLiteDatabase sQLiteDatabaseM78872a = m78872a();
            if (sQLiteDatabaseM78872a != null) {
                return sQLiteDatabaseM78872a.query(str, strArr, str2, strArr2, null, null, str3);
            }
            return null;
        } catch (SQLiteException e) {
            this.f71706d = false;
            C23217h.m79522a(e);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public Uri m78877a(Uri uri, ContentValues contentValues) {
        try {
            SQLiteDatabase sQLiteDatabaseM78872a = m78872a();
            if (sQLiteDatabaseM78872a != null && contentValues.containsKey(ooOOO0Oo.OooO0Oo) && contentValues.containsKey("result")) {
                return ContentUris.withAppendedId(uri, sQLiteDatabaseM78872a.insertWithOnConflict(ooOOO0Oo.OooO0O0, null, contentValues, 5));
            }
            return uri;
        } catch (Exception e) {
            C23217h.m79522a(e);
            return uri;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m78878a(int i, Uri uri, ContentValues contentValues) {
        try {
            if (i == 2) {
                this.f71708f = contentValues.getAsInteger(ooOOO0Oo.OooO0oo).intValue();
            } else {
                if (i != 6) {
                    return;
                }
                this.f71709g = contentValues.getAsInteger(ooOOO0Oo.OooOOO).intValue();
                this.f71703a.notifyChange(uri, null);
            }
        } catch (Exception e) {
            C23217h.m79522a(e);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m78879a(UriMatcher uriMatcher, String str) {
        try {
            uriMatcher.addURI(str, "events", 1);
            uriMatcher.addURI(str, ooOOO0Oo.OooO0oo, 2);
            uriMatcher.addURI(str, ooOOO0Oo.OooO, 3);
            uriMatcher.addURI(str, ooOOO0Oo.OooOO0O, 4);
            uriMatcher.addURI(str, ooOOO0Oo.OooOO0, 5);
            uriMatcher.addURI(str, ooOOO0Oo.OooOOO, 6);
            uriMatcher.addURI(str, ooOOO0Oo.OooOOoo, 7);
            uriMatcher.addURI(str, ooOOO0Oo.OooO0O0, 8);
            uriMatcher.addURI(str, ooOOO0Oo.OooOO0o, 9);
            uriMatcher.addURI(str, ooOOO0Oo.OooOOO0, 10);
            uriMatcher.addURI(str, ooOOO0Oo.OooOOo0, 11);
            uriMatcher.addURI(str, ooOOO0Oo.OooOOo, 12);
        } catch (Exception e) {
            C23217h.m79522a(e);
        }
    }

    /* JADX INFO: renamed from: b */
    public Uri m78880b(Uri uri, ContentValues contentValues) {
        try {
            SQLiteDatabase sQLiteDatabaseM78872a = m78872a();
            if (sQLiteDatabaseM78872a != null && contentValues.containsKey("data") && contentValues.containsKey(ooOOO0Oo.OooOo0)) {
                return ContentUris.withAppendedId(uri, sQLiteDatabaseM78872a.insert("events", "_id", contentValues));
            }
            return uri;
        } catch (Exception e) {
            C23217h.m79522a(e);
            return uri;
        }
    }
}
