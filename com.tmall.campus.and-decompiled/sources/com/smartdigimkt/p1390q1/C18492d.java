package com.smartdigimkt.p1390q1;

import com.smartdigimkt.sdk.api.business.omsdk.IOmsdkHandler;

/* JADX INFO: renamed from: com.smartdigimkt.q1.d */
/* JADX INFO: loaded from: classes6.dex */
public final class C18492d {

    /* JADX INFO: renamed from: b */
    public static volatile C18492d f68338b;

    /* JADX INFO: renamed from: a */
    public IOmsdkHandler f68339a;

    /* JADX INFO: renamed from: a */
    public static C18492d m77479a() {
        if (f68338b == null) {
            synchronized (C18492d.class) {
                try {
                    if (f68338b == null) {
                        f68338b = new C18492d();
                    }
                } finally {
                }
            }
        }
        return f68338b;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m77480b() {
        IOmsdkHandler iOmsdkHandler = this.f68339a;
        if (iOmsdkHandler != null) {
            return iOmsdkHandler.supportOmsdk();
        }
        return false;
    }
}
