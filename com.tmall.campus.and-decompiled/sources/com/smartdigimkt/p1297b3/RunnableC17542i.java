package com.smartdigimkt.p1297b3;

import android.database.sqlite.SQLiteDatabase;
import com.anythink.core.common.p119f.C4584i;
import com.smartdigimkt.p1331g3.C17985i;

/* JADX INFO: renamed from: com.smartdigimkt.b3.i */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC17542i implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C17544k f65120a;

    public RunnableC17542i(C17544k c17544k) {
        this.f65120a = c17544k;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SQLiteDatabase sQLiteDatabaseM76958b;
        C17985i c17985i = this.f65120a.f65125b;
        c17985i.getClass();
        try {
            String str = "create_time < " + (System.currentTimeMillis() - 86400000);
            synchronized (c17985i) {
                sQLiteDatabaseM76958b = c17985i.f66530a.m76958b();
            }
            if (sQLiteDatabaseM76958b == null) {
                return;
            }
            c17985i.m76954b().delete(C4584i.a.f12086a, str, null);
        } catch (Exception unused) {
        }
    }
}
