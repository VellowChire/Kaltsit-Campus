package com.anythink.core.common.p119f;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import com.anythink.core.common.p191u.p192a.p193a.C5134a;
import com.anythink.core.common.p191u.p192a.p193a.C5135b;

/* JADX INFO: renamed from: com.anythink.core.common.f.r */
/* JADX INFO: loaded from: classes2.dex */
public class C4593r extends AbstractC4579d {

    /* JADX INFO: renamed from: a */
    private static C4593r f12181a;

    /* JADX INFO: renamed from: e */
    private static void m8608e() {
    }

    /* JADX INFO: renamed from: f */
    private static void m8609f() {
    }

    @Override // com.anythink.core.common.p119f.AbstractC4579d
    /* JADX INFO: renamed from: b */
    public final void mo8504b(SQLiteDatabase sQLiteDatabase) {
    }

    @Override // com.anythink.core.common.p119f.AbstractC4579d
    /* JADX INFO: renamed from: d */
    public final int mo8506d() {
        return 2;
    }

    private C4593r(Context context) {
        super(context);
    }

    /* JADX INFO: renamed from: a */
    public static C4593r m8605a(Context context) {
        if (f12181a == null) {
            synchronized (C4593r.class) {
                try {
                    if (f12181a == null) {
                        f12181a = new C4593r(context.getApplicationContext());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f12181a;
    }

    @Override // com.anythink.core.common.p119f.AbstractC4579d
    /* JADX INFO: renamed from: c */
    public final String mo8505c() {
        return "anythink_upload.db";
    }

    /* JADX INFO: renamed from: c */
    private static void m8606c(SQLiteDatabase sQLiteDatabase) {
        try {
            sQLiteDatabase.execSQL("ALTER TABLE agent_request_info ADD COLUMN create_time INTEGER DEFAULT 0");
            sQLiteDatabase.execSQL("UPDATE agent_request_info SET create_time = rowid");
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: d */
    private void m8607d(SQLiteDatabase sQLiteDatabase) {
        try {
            sQLiteDatabase.execSQL(C5134a.a.f17263f);
            sQLiteDatabase.execSQL(C5135b.a.f17273g);
            mo8502a(sQLiteDatabase, 0, 2);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.anythink.core.common.p119f.AbstractC4579d
    /* JADX INFO: renamed from: a */
    public final void mo8501a(SQLiteDatabase sQLiteDatabase) {
        try {
            sQLiteDatabase.execSQL(C5134a.a.f17263f);
            sQLiteDatabase.execSQL(C5135b.a.f17273g);
            mo8502a(sQLiteDatabase, 0, 2);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.anythink.core.common.p119f.AbstractC4579d
    /* JADX INFO: renamed from: a */
    public final void mo8502a(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        if (i < 2) {
            try {
                sQLiteDatabase.execSQL("ALTER TABLE agent_request_info ADD COLUMN create_time INTEGER DEFAULT 0");
                sQLiteDatabase.execSQL("UPDATE agent_request_info SET create_time = rowid");
            } catch (Throwable unused) {
            }
        }
    }
}
