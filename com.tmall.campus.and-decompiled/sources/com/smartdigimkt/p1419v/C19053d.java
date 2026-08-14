package com.smartdigimkt.p1419v;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.smartdigimkt.v.d */
/* JADX INFO: loaded from: classes6.dex */
public final class C19053d {

    /* JADX INFO: renamed from: b */
    public static volatile C19053d f70252b;

    /* JADX INFO: renamed from: a */
    public final ConcurrentHashMap f70253a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a */
    public static C19053d m77965a() {
        if (f70252b == null) {
            synchronized (C19053d.class) {
                try {
                    if (f70252b == null) {
                        f70252b = new C19053d();
                    }
                } finally {
                }
            }
        }
        return f70252b;
    }
}
