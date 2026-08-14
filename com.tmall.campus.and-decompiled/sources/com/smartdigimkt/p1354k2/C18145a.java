package com.smartdigimkt.p1354k2;

import java.util.HashMap;

/* JADX INFO: renamed from: com.smartdigimkt.k2.a */
/* JADX INFO: loaded from: classes6.dex */
public final class C18145a {

    /* JADX INFO: renamed from: b */
    public static volatile C18145a f67431b;

    /* JADX INFO: renamed from: a */
    public final HashMap f67432a = new HashMap();

    /* JADX INFO: renamed from: a */
    public static C18145a m77236a() {
        if (f67431b == null) {
            synchronized (C18145a.class) {
                try {
                    if (f67431b == null) {
                        f67431b = new C18145a();
                    }
                } finally {
                }
            }
        }
        return f67431b;
    }
}
