package com.smartdigimkt.p1419v;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.smartdigimkt.v.y */
/* JADX INFO: loaded from: classes6.dex */
public final class C19079y {

    /* JADX INFO: renamed from: b */
    public static volatile C19079y f70324b;

    /* JADX INFO: renamed from: a */
    public final ConcurrentHashMap f70325a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a */
    public static C19079y m77982a() {
        if (f70324b == null) {
            synchronized (C19079y.class) {
                try {
                    if (f70324b == null) {
                        f70324b = new C19079y();
                    }
                } finally {
                }
            }
        }
        return f70324b;
    }
}
