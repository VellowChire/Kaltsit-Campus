package com.smartdigimkt.p1331g3;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import com.anythink.core.common.p119f.C4590o;
import com.smartdigimkt.p1343i3.C18077f;

/* JADX INFO: renamed from: com.smartdigimkt.g3.o */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC17991o implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C18077f f66551a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C17992p f66552b;

    public RunnableC17991o(C17992p c17992p, C18077f c18077f) {
        this.f66552b = c17992p;
        this.f66551a = c18077f;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SQLiteDatabase sQLiteDatabaseM76958b;
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("type", Integer.valueOf(this.f66551a.f66988a));
            contentValues.put("unit_id", this.f66551a.f66989b);
            contentValues.put(C4590o.a.f12152e, Integer.valueOf(this.f66551a.f66992e));
            contentValues.put("show_count", Integer.valueOf(this.f66551a.f66991d));
            contentValues.put(C4590o.a.f12154g, Long.valueOf(this.f66551a.f66990c));
            C17992p c17992p = this.f66552b;
            String str = c17992p.f66554b;
            synchronized (c17992p) {
                sQLiteDatabaseM76958b = c17992p.f66530a.m76958b();
            }
            sQLiteDatabaseM76958b.update(C4590o.a.f12148a, contentValues, "type = ? and unit_id = ?", new String[]{String.valueOf(this.f66551a.f66988a), this.f66551a.f66989b});
        } catch (Exception unused) {
        }
    }
}
