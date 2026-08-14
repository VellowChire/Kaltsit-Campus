package com.anythink.core.common.p119f;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

/* JADX INFO: renamed from: com.anythink.core.common.f.d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4579d {

    /* JADX INFO: renamed from: a */
    private a f12021a;

    /* JADX INFO: renamed from: a */
    public abstract void mo8501a(SQLiteDatabase sQLiteDatabase);

    /* JADX INFO: renamed from: a */
    public abstract void mo8502a(SQLiteDatabase sQLiteDatabase, int i, int i2);

    /* JADX INFO: renamed from: b */
    public abstract void mo8504b(SQLiteDatabase sQLiteDatabase);

    /* JADX INFO: renamed from: c */
    public abstract String mo8505c();

    /* JADX INFO: renamed from: d */
    public abstract int mo8506d();

    public AbstractC4579d(Context context) {
        this.f12021a = new a(context, mo8505c(), mo8506d());
    }

    /* JADX INFO: renamed from: a */
    public final synchronized SQLiteDatabase m8500a() {
        return this.f12021a.getReadableDatabase();
    }

    /* JADX INFO: renamed from: b */
    public final synchronized SQLiteDatabase m8503b() {
        SQLiteDatabase writableDatabase;
        try {
            writableDatabase = this.f12021a.getWritableDatabase();
        } catch (Exception unused) {
            writableDatabase = null;
        }
        return writableDatabase;
    }

    /* JADX INFO: renamed from: com.anythink.core.common.f.d$a */
    public class a extends SQLiteOpenHelper {
        public a(Context context, String str, int i) {
            super(context, str, (SQLiteDatabase.CursorFactory) null, i);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onCreate(SQLiteDatabase sQLiteDatabase) {
            AbstractC4579d.this.mo8501a(sQLiteDatabase);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
            AbstractC4579d.this.mo8502a(sQLiteDatabase, i, i2);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
            AbstractC4579d.this.mo8504b(sQLiteDatabase);
        }
    }
}
