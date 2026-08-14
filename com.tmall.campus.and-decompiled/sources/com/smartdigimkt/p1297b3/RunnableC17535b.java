package com.smartdigimkt.p1297b3;

import android.content.ContentValues;
import com.anythink.core.common.p119f.C4591p;
import com.smartdigimkt.p1331g3.C17993q;

/* JADX INFO: renamed from: com.smartdigimkt.b3.b */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC17535b implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f65104a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f65105b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C17539f f65106c;

    public RunnableC17535b(C17539f c17539f, String str, String str2, String str3, String str4) {
        this.f65106c = c17539f;
        this.f65104a = str3;
        this.f65105b = str4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C17993q c17993q = this.f65106c.f65115a;
        String str = this.f65104a;
        String str2 = this.f65105b;
        synchronized (c17993q) {
            if (c17993q.m76954b() == null) {
                return;
            }
            try {
                ContentValues contentValues = new ContentValues();
                contentValues.put(C4591p.a.f12165g, str2);
                if (c17993q.m76997a(str)) {
                    c17993q.m76954b().update(C4591p.a.f12159a, contentValues, "bid_id = ? ", new String[]{str});
                }
            } catch (Exception unused) {
            }
        }
    }
}
