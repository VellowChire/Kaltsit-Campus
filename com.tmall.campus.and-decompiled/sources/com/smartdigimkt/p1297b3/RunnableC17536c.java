package com.smartdigimkt.p1297b3;

import android.content.Context;
import android.text.TextUtils;
import com.anythink.core.common.p119f.C4591p;
import com.smartdigimkt.p1331g3.C17980d;
import com.smartdigimkt.p1331g3.C17993q;

/* JADX INFO: renamed from: com.smartdigimkt.b3.c */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC17536c implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Context f65107a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f65108b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C17539f f65109c;

    public RunnableC17536c(C17539f c17539f, Context context, String str) {
        this.f65109c = c17539f;
        this.f65107a = context;
        this.f65108b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C17539f c17539f = this.f65109c;
        if (c17539f.f65115a == null) {
            c17539f.f65115a = C17993q.m76996a(C17980d.m76955a(this.f65107a.getApplicationContext()));
        }
        C17993q c17993q = this.f65109c.f65115a;
        String str = this.f65108b;
        synchronized (c17993q) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    c17993q.m76954b().delete(C4591p.a.f12159a, "bid_id = ? ", new String[]{str});
                }
            } finally {
            }
        }
    }
}
