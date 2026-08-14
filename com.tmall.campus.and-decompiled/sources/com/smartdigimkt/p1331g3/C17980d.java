package com.smartdigimkt.p1331g3;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import com.anythink.core.common.p119f.C4577b;
import com.anythink.core.common.p119f.C4581f;
import com.anythink.core.common.p119f.C4583h;
import com.anythink.core.common.p119f.C4584i;
import com.anythink.core.common.p119f.C4586k;
import com.anythink.core.common.p119f.C4589n;
import com.anythink.core.common.p119f.C4590o;
import com.anythink.core.common.p119f.C4591p;
import com.anythink.core.common.p119f.C4594s;

/* JADX INFO: renamed from: com.smartdigimkt.g3.d */
/* JADX INFO: loaded from: classes6.dex */
public final class C17980d {

    /* JADX INFO: renamed from: b */
    public static C17980d f66532b;

    /* JADX INFO: renamed from: a */
    public final C17979c f66533a;

    public C17980d(Context context) {
        this.f66533a = new C17979c(this, context);
    }

    /* JADX INFO: renamed from: a */
    public final synchronized SQLiteDatabase m76957a() {
        return this.f66533a.getReadableDatabase();
    }

    /* JADX INFO: renamed from: b */
    public final synchronized SQLiteDatabase m76958b() {
        SQLiteDatabase writableDatabase;
        try {
            writableDatabase = this.f66533a.getWritableDatabase();
        } catch (Exception unused) {
            writableDatabase = null;
        }
        return writableDatabase;
    }

    /* JADX INFO: renamed from: a */
    public static C17980d m76955a(Context context) {
        if (f66532b == null) {
            synchronized (C17980d.class) {
                try {
                    if (f66532b == null) {
                        f66532b = new C17980d(context.getApplicationContext());
                    }
                } finally {
                }
            }
        }
        return f66532b;
    }

    /* JADX INFO: renamed from: a */
    public static void m76956a(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        while (i < i2) {
            if (i == 1) {
                sQLiteDatabase.execSQL(C4581f.a.f12031f);
                sQLiteDatabase.execSQL(C4586k.a.f12119i);
                sQLiteDatabase.execSQL(C4590o.a.f12155h);
                sQLiteDatabase.execSQL(C4591p.a.f12168j);
                sQLiteDatabase.execSQL(C4584i.a.f12093h);
                sQLiteDatabase.execSQL(C4583h.a.f12082f);
                sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS inspect_info(inspect_id TEXT, inspect_result INTEGER, inspect_name TEXT, update_time INTEGER )");
                sQLiteDatabase.execSQL(C4594s.a.f12191h);
                sQLiteDatabase.execSQL(C4589n.b.f12145i);
                sQLiteDatabase.execSQL(AbstractC17982f.f66538d);
                sQLiteDatabase.execSQL(C4577b.a.f12019h);
            }
            i++;
        }
    }
}
