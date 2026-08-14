package com.smartdigimkt.p1385p3;

import java.util.Map;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: com.smartdigimkt.p3.a */
/* JADX INFO: loaded from: classes6.dex */
public final class CallableC18466a implements Callable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C18471f f68261a;

    public CallableC18466a(C18471f c18471f) {
        this.f68261a = c18471f;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        synchronized (this.f68261a) {
            try {
                C18471f c18471f = this.f68261a;
                if (c18471f.f68279h == null) {
                    return null;
                }
                while (c18471f.f68278g > c18471f.f68276e) {
                    c18471f.m77452d((String) ((Map.Entry) c18471f.f68280i.entrySet().iterator().next()).getKey());
                }
                if (this.f68261a.m77446a()) {
                    this.f68261a.m77451d();
                    this.f68261a.f68281j = 0;
                }
                return null;
            } finally {
            }
        }
    }
}
