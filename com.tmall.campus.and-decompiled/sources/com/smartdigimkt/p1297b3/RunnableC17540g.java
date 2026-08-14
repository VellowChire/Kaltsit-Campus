package com.smartdigimkt.p1297b3;

import android.content.ContentValues;
import com.anythink.core.common.p119f.C4584i;
import com.smartdigimkt.p1331g3.C17985i;
import com.smartdigimkt.p1343i3.C18073b;

/* JADX INFO: renamed from: com.smartdigimkt.b3.g */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC17540g implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C18073b f65116a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C17544k f65117b;

    public RunnableC17540g(C17544k c17544k, C18073b c18073b) {
        this.f65117b = c17544k;
        this.f65116a = c18073b;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C18073b c18073b = this.f65116a;
        String str = c18073b.f67010o0;
        String str2 = c18073b.f67011p0;
        int i = c18073b.f67012q0;
        C17985i c17985i = this.f65117b.f65125b;
        synchronized (c17985i) {
            if (c17985i.m76954b() != null) {
                if (i <= 0) {
                    return;
                }
                if (c17985i.m76973a(str, str2) == null) {
                    try {
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("dsp_id", str);
                        contentValues.put("dsp_offer_id", str2);
                        contentValues.put(C4584i.a.f12089d, Integer.valueOf(i));
                        contentValues.put("show_count", (Integer) 0);
                        contentValues.put("create_time", Long.valueOf(System.currentTimeMillis()));
                        contentValues.put("last_update_time", Long.valueOf(System.currentTimeMillis()));
                        c17985i.m76954b().insert(C4584i.a.f12086a, null, contentValues);
                    } catch (Exception unused) {
                    }
                }
            }
        }
    }
}
