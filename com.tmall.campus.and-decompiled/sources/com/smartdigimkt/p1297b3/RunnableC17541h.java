package com.smartdigimkt.p1297b3;

import android.content.ContentValues;
import com.anythink.core.common.p119f.C4584i;
import com.smartdigimkt.p1331g3.C17985i;
import com.smartdigimkt.p1343i3.C18073b;

/* JADX INFO: renamed from: com.smartdigimkt.b3.h */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC17541h implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C18073b f65118a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C17544k f65119b;

    public RunnableC17541h(C17544k c17544k, C18073b c18073b) {
        this.f65119b = c17544k;
        this.f65118a = c18073b;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C18073b c18073b = this.f65118a;
        String str = c18073b.f67010o0;
        String str2 = c18073b.f67011p0;
        int i = c18073b.f67012q0;
        C17985i c17985i = this.f65119b.f65125b;
        synchronized (c17985i) {
            if (c17985i.m76954b() != null) {
                if (i <= 0) {
                    return;
                }
                C17554u c17554uM76973a = c17985i.m76973a(str, str2);
                if (c17554uM76973a != null) {
                    try {
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("dsp_id", str);
                        contentValues.put("dsp_offer_id", str2);
                        contentValues.put(C4584i.a.f12089d, Integer.valueOf(i));
                        contentValues.put("show_count", Integer.valueOf(c17554uM76973a.f65149c + 1));
                        contentValues.put("last_update_time", Long.valueOf(System.currentTimeMillis()));
                        c17985i.m76954b().update(C4584i.a.f12086a, contentValues, "dsp_id = ? and dsp_offer_id = ? ", new String[]{str, str2});
                    } catch (Exception unused) {
                    }
                }
            }
        }
    }
}
