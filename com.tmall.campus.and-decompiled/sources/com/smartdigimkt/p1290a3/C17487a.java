package com.smartdigimkt.p1290a3;

import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.smartdigimkt.a3.a */
/* JADX INFO: loaded from: classes6.dex */
public final class C17487a {

    /* JADX INFO: renamed from: a */
    public static volatile C17487a f65024a;

    public C17487a() {
        new CopyOnWriteArrayList();
        new AtomicBoolean(false);
    }

    /* JADX INFO: renamed from: a */
    public static C17487a m76478a() {
        if (f65024a == null) {
            synchronized (C17487a.class) {
                try {
                    if (f65024a == null) {
                        f65024a = new C17487a();
                    }
                } finally {
                }
            }
        }
        return f65024a;
    }
}
