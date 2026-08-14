package com.smartdigimkt.p1414u0;

import com.smartdigimkt.p1420v0.AbstractC19100t;
import com.smartdigimkt.p1420v0.ThreadFactoryC19099s;
import java.io.IOException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: renamed from: com.smartdigimkt.u0.a0 */
/* JADX INFO: loaded from: classes6.dex */
public final class C18973a0 {

    /* JADX INFO: renamed from: a */
    public final ExecutorService f70067a;

    /* JADX INFO: renamed from: b */
    public HandlerC18997w f70068b;

    /* JADX INFO: renamed from: c */
    public IOException f70069c;

    public C18973a0() {
        int i = AbstractC19100t.f70365a;
        this.f70067a = Executors.newSingleThreadExecutor(new ThreadFactoryC19099s());
    }
}
