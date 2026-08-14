package com.smartdigimkt.p1297b3;

import android.content.ContentValues;
import com.anythink.core.common.p119f.C4591p;
import com.smartdigimkt.p1331g3.C17993q;

/* JADX INFO: renamed from: com.smartdigimkt.b3.e */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC17538e implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f65111a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f65112b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C17539f f65113c;

    public RunnableC17538e(C17539f c17539f, String str, String str2) {
        this.f65113c = c17539f;
        this.f65111a = str;
        this.f65112b = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C17993q c17993q = this.f65113c.f65115a;
        String str = this.f65111a;
        String str2 = this.f65112b;
        synchronized (c17993q) {
            if (c17993q.m76954b() == null) {
                return;
            }
            try {
                ContentValues contentValues = new ContentValues();
                contentValues.put(C4591p.a.f12167i, str2);
                if (c17993q.m76997a(str)) {
                    str2.length();
                    c17993q.m76954b().update(C4591p.a.f12159a, contentValues, "bid_id = ? ", new String[]{str});
                } else {
                    str2.length();
                }
            } catch (Exception unused) {
            }
        }
    }
}
