package com.smartdigimkt.p1417u3;

import android.content.Context;
import android.content.Intent;
import com.smartdigimkt.p1300c.AbstractC17571i;
import com.smartdigimkt.p1318e3.C17794a;

/* JADX INFO: renamed from: com.smartdigimkt.u3.f */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC19027f implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f70181a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f70182b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Context f70183c;

    public RunnableC19027f(Context context, String str, String str2) {
        this.f70181a = str;
        this.f70182b = str2;
        this.f70183c = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Intent intent = new Intent();
        intent.setAction(this.f70181a + "_log_agent");
        intent.putExtra(AbstractC17571i.m76523a(new StringBuilder(), this.f70181a, "_log_agent_data"), this.f70182b);
        intent.addFlags(8);
        C17794a.m76777a(this.f70183c).m76779a(intent);
    }
}
