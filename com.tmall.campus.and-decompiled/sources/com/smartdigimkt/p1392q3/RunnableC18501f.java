package com.smartdigimkt.p1392q3;

import com.smartdigimkt.p1443z.C19277m;

/* JADX INFO: renamed from: com.smartdigimkt.q3.f */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18501f implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C19277m f68359a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f68360b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f68361c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ String f68362d;

    public RunnableC18501f(C19277m c19277m, String str, int i, String str2) {
        this.f68359a = c19277m;
        this.f68360b = str;
        this.f68361c = i;
        this.f68362d = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f68359a.m78373a(this.f68361c, this.f68360b, this.f68362d);
    }
}
