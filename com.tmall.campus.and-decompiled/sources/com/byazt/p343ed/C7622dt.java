package com.byazt.p343ed;

import android.content.ContentValues;
import android.content.Context;
import android.database.AbstractCursor;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.text.TextUtils;
import com.byazt.p505ln.C8826qa;
import com.byazt.p575oy.C9414td;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.xek.C10692a;
import com.byazt.xek.C10694vf;

/* JADX INFO: renamed from: com.byazt.ed.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 938, 71})
public class C7622dt {

    /* JADX INFO: renamed from: a */
    public static final Object f32457a = new Object();

    /* JADX INFO: renamed from: dt */
    public final String f32458dt;

    /* JADX INFO: renamed from: t */
    public final Context f32459t;

    /* JADX INFO: renamed from: vf */
    public SQLiteDatabase f32460vf = null;

    public C7622dt(Context context, String str) {
        this.f32459t = context;
        this.f32458dt = str;
    }

    /* JADX INFO: renamed from: vf */
    public void m33006vf() {
        SQLiteOpenHelper c10694vf;
        try {
            SQLiteDatabase sQLiteDatabase = this.f32460vf;
            if (sQLiteDatabase != null && sQLiteDatabase.isOpen()) {
                return;
            }
            synchronized (f32457a) {
                try {
                    SQLiteDatabase sQLiteDatabase2 = this.f32460vf;
                    if (sQLiteDatabase2 == null || !sQLiteDatabase2.isOpen()) {
                        if (TextUtils.equals(this.f32458dt, "ttopensdk.db")) {
                            c10694vf = new C10692a(this.f32459t, C9414td.f41929dt >= 7100 ? 13 : 12);
                        } else {
                            c10694vf = TextUtils.equals(this.f32458dt, "ttopensdk2.db") ? new C10694vf(this.f32459t) : null;
                        }
                        if (c10694vf != null) {
                            this.f32460vf = c10694vf.getWritableDatabase();
                        }
                    }
                } finally {
                }
            }
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
            if (m33001w()) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public SQLiteDatabase m33002a() {
        return this.f32460vf;
    }

    /* JADX INFO: renamed from: vf */
    public void m33007vf(String str) throws SQLException {
        try {
            m33006vf();
            this.f32460vf.execSQL(str);
        } catch (Throwable th) {
            if (m33001w()) {
                throw th;
            }
        }
    }

    public Cursor query(String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5) {
        try {
            m33006vf();
            return this.f32460vf.query(str, strArr, str2, strArr2, str3, str4, str5);
        } catch (Throwable th) {
            vf vfVar = new vf();
            if (m33001w()) {
                throw th;
            }
            return vfVar;
        }
    }

    public int update(String str, ContentValues contentValues, String str2, String[] strArr) throws Exception {
        try {
            m33006vf();
            return this.f32460vf.update(str, contentValues, str2, strArr);
        } catch (Exception e) {
            C8826qa.m41139vf(e);
            if (m33001w()) {
                throw e;
            }
            return 0;
        }
    }

    public long insert(String str, String str2, ContentValues contentValues) throws Exception {
        try {
            m33006vf();
            return this.f32460vf.insert(str, str2, contentValues);
        } catch (Exception e) {
            C8826qa.m41139vf(e);
            if (m33001w()) {
                throw e;
            }
            return -1L;
        }
    }

    public int delete(String str, String str2, String[] strArr) throws Exception {
        try {
            m33006vf();
            return this.f32460vf.delete(str, str2, strArr);
        } catch (Exception e) {
            C8826qa.m41139vf(e);
            if (m33001w()) {
                throw e;
            }
            return 0;
        }
    }

    /* JADX INFO: renamed from: t */
    public void m33005t() {
        m33006vf();
        SQLiteDatabase sQLiteDatabase = this.f32460vf;
        if (sQLiteDatabase == null) {
            return;
        }
        sQLiteDatabase.beginTransaction();
    }

    /* JADX INFO: renamed from: dt */
    public void m33003dt() {
        m33006vf();
        SQLiteDatabase sQLiteDatabase = this.f32460vf;
        if (sQLiteDatabase == null) {
            return;
        }
        sQLiteDatabase.setTransactionSuccessful();
    }

    /* JADX INFO: renamed from: i */
    public void m33004i() {
        m33006vf();
        SQLiteDatabase sQLiteDatabase = this.f32460vf;
        if (sQLiteDatabase == null) {
            return;
        }
        sQLiteDatabase.endTransaction();
    }

    /* JADX INFO: renamed from: w */
    private boolean m33001w() {
        SQLiteDatabase sQLiteDatabase = this.f32460vf;
        return sQLiteDatabase != null && sQLiteDatabase.inTransaction();
    }

    /* JADX INFO: renamed from: com.byazt.ed.dt$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 938, 111})
    public class vf extends AbstractCursor {
        @Override // android.database.AbstractCursor, android.database.Cursor
        public int getCount() {
            return 0;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public double getDouble(int i) {
            return 0.0d;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public float getFloat(int i) {
            return 0.0f;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public int getInt(int i) {
            return 0;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public long getLong(int i) {
            return 0L;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public short getShort(int i) {
            return (short) 0;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public String getString(int i) {
            return null;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public boolean isNull(int i) {
            return true;
        }

        private vf() {
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public String[] getColumnNames() {
            return new String[0];
        }
    }
}
