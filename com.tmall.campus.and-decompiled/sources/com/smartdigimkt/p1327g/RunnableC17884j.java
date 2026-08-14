package com.smartdigimkt.p1327g;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import com.anythink.core.common.p119f.C4582g;
import com.smartdigimkt.p1331g3.C17983g;
import com.smartdigimkt.p1343i3.C18076e;

/* JADX INFO: renamed from: com.smartdigimkt.g.j */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC17884j implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C17892r f66110a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C17889o f66111b;

    public RunnableC17884j(C17889o c17889o, C17892r c17892r) {
        this.f66111b = c17889o;
        this.f66110a = c17892r;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C17983g c17983g = this.f66111b.f66122b;
        if (c17983g != null) {
            C18076e c18076e = new C18076e();
            C17892r c17892r = this.f66110a;
            c18076e.f66962a = c17892r.f66152o;
            c18076e.f66959K = c17892r.f66144g;
            synchronized (c17983g) {
                try {
                    SQLiteDatabase sQLiteDatabaseM76954b = c17983g.m76954b();
                    if (c17983g.m76967b(c18076e)) {
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("progress", Long.valueOf(c18076e.f66959K));
                        sQLiteDatabaseM76954b.update(C4582g.a.f12049a, contentValues, "unique_id = ?", new String[]{c18076e.f66962a});
                    }
                } catch (Throwable th) {
                    th.getMessage();
                }
            }
        }
    }
}
