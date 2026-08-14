package com.smartdigimkt.p1417u3;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.smartdigimkt.u3.a */
/* JADX INFO: loaded from: classes6.dex */
public final class C19022a {

    /* JADX INFO: renamed from: b */
    public static volatile C19022a f70170b;

    /* JADX INFO: renamed from: a */
    public final ConcurrentHashMap f70171a = new ConcurrentHashMap(2);

    /* JADX INFO: renamed from: a */
    public static C19022a m77904a() {
        if (f70170b == null) {
            synchronized (C19022a.class) {
                try {
                    if (f70170b == null) {
                        f70170b = new C19022a();
                    }
                } finally {
                }
            }
        }
        return f70170b;
    }
}
