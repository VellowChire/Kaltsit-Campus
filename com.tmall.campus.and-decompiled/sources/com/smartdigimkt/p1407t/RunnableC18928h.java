package com.smartdigimkt.p1407t;

import android.content.Context;
import com.smartdigimkt.p1338h4.InterfaceC18021b;
import com.smartdigimkt.p1368m4.C18249g;
import com.smartdigimkt.p1383p1.C18442b;
import com.smartdigimkt.p1383p1.C18444d;

/* JADX INFO: renamed from: com.smartdigimkt.t.h */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18928h implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ RunnableC18929i f69932a;

    public RunnableC18928h(RunnableC18929i runnableC18929i) {
        this.f69932a = runnableC18929i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C18444d c18444dM77410a = C18444d.m77410a();
        Context context = this.f69932a.f69933a.f69942g;
        if (c18444dM77410a.m77414b()) {
            String str = c18444dM77410a.f68187c;
            c18444dM77410a.f68189e = true;
            try {
                new C18249g(str).mo76528a(1, (InterfaceC18021b) new C18442b(c18444dM77410a, context));
            } catch (Throwable unused) {
                c18444dM77410a.f68189e = false;
            }
        }
    }
}
