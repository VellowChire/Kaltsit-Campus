package com.smartdigimkt.p1396r1;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.smartdigimkt.r1.l0 */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18661l0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ List f68630a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ RunnableC18677n0 f68631b;

    public RunnableC18661l0(RunnableC18677n0 runnableC18677n0, ArrayList arrayList) {
        this.f68631b = runnableC18677n0;
        this.f68630a = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C18728u0 c18728u0 = this.f68631b.f68655a;
        if (c18728u0 != null) {
            c18728u0.m77571a(this.f68630a);
        }
    }
}
