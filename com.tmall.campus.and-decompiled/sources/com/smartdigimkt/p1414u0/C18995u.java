package com.smartdigimkt.p1414u0;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.smartdigimkt.u0.u */
/* JADX INFO: loaded from: classes6.dex */
public final class C18995u {

    /* JADX INFO: renamed from: a */
    public final HashMap f70133a = new HashMap();

    /* JADX INFO: renamed from: b */
    public Map f70134b;

    /* JADX INFO: renamed from: a */
    public final synchronized Map m77902a() {
        try {
            if (this.f70134b == null) {
                this.f70134b = Collections.unmodifiableMap(new HashMap(this.f70133a));
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f70134b;
    }
}
