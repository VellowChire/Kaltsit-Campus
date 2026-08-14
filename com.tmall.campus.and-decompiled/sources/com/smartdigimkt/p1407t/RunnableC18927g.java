package com.smartdigimkt.p1407t;

import android.content.Context;
import com.smartdigimkt.p1338h4.InterfaceC18021b;
import com.smartdigimkt.p1368m4.C18249g;
import com.smartdigimkt.p1383p1.C18450j;
import com.smartdigimkt.p1383p1.C18451k;
import com.smartdigimkt.p1383p1.C18453m;

/* JADX INFO: renamed from: com.smartdigimkt.t.g */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18927g implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ RunnableC18929i f69931a;

    public RunnableC18927g(RunnableC18929i runnableC18929i) {
        this.f69931a = runnableC18929i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C18453m c18453mM77418a = C18453m.m77418a();
        Context context = this.f69931a.f69933a.f69942g;
        if (c18453mM77418a.m77421b()) {
            c18453mM77418a.f68224i = true;
            try {
                new C18249g(c18453mM77418a.f68219d).mo76528a(1, (InterfaceC18021b) new C18450j(c18453mM77418a, context));
            } catch (Throwable unused) {
                c18453mM77418a.f68224i = false;
            }
        }
        C18453m c18453mM77418a2 = C18453m.m77418a();
        Context context2 = this.f69931a.f69933a.f69942g;
        if (c18453mM77418a2.m77422c()) {
            c18453mM77418a2.f68225j = true;
            try {
                new C18249g(c18453mM77418a2.f68221f).mo76528a(1, (InterfaceC18021b) new C18451k(c18453mM77418a2, context2));
            } catch (Throwable unused2) {
                c18453mM77418a2.f68225j = false;
            }
        }
    }
}
