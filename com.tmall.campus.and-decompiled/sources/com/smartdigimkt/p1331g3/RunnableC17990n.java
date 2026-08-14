package com.smartdigimkt.p1331g3;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.anythink.core.common.p119f.C4590o;

/* JADX INFO: renamed from: com.smartdigimkt.g3.n */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC17990n implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f66547a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f66548b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f66549c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C17992p f66550d;

    public RunnableC17990n(C17992p c17992p, String str, int i, String str2) {
        this.f66550d = c17992p;
        this.f66547a = str;
        this.f66548b = i;
        this.f66549c = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SQLiteDatabase sQLiteDatabaseM76957a;
        C17992p c17992p = this.f66550d;
        String str = this.f66547a;
        int i = this.f66548b;
        String str2 = this.f66549c;
        synchronized (c17992p) {
            sQLiteDatabaseM76957a = c17992p.f66530a.m76957a();
        }
        Cursor cursorQuery = sQLiteDatabaseM76957a.query(C4590o.a.f12148a, null, "adsource_id = ? and type = ? and unit_id = ?", new String[]{str, String.valueOf(i), str2}, null, null, null);
        if (cursorQuery != null && cursorQuery.getCount() > 0) {
            cursorQuery.close();
            return;
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        this.f66550d.m76993a(this.f66548b, this.f66547a, this.f66549c);
    }
}
