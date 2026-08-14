package com.smartdigimkt.p1419v;

import com.smartdigimkt.p1429w3.C19175c;
import com.smartdigimkt.p1429w3.C19178f;
import com.smartdigimkt.p1440y2.C19229g;

/* JADX INFO: renamed from: com.smartdigimkt.v.h0 */
/* JADX INFO: loaded from: classes6.dex */
public final class C19062h0 {

    /* JADX INFO: renamed from: c */
    public static volatile C19062h0 f70281c;

    /* JADX INFO: renamed from: a */
    public final C19175c f70282a;

    /* JADX INFO: renamed from: b */
    public final C19178f f70283b;

    public C19062h0() {
        C19229g.m78213f().m78225d();
        this.f70282a = new C19175c(1, 50);
        this.f70283b = new C19178f(1);
    }

    /* JADX INFO: renamed from: a */
    public static C19062h0 m77973a() {
        if (f70281c == null) {
            synchronized (C19054d0.class) {
                try {
                    if (f70281c == null) {
                        f70281c = new C19062h0();
                    }
                } finally {
                }
            }
        }
        return f70281c;
    }
}
