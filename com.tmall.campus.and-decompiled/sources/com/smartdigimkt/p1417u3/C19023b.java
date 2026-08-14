package com.smartdigimkt.p1417u3;

import com.smartdigimkt.p1343i3.C18078g;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.smartdigimkt.u3.b */
/* JADX INFO: loaded from: classes6.dex */
public final class C19023b {

    /* JADX INFO: renamed from: c */
    public static volatile C19023b f70172c;

    /* JADX INFO: renamed from: a */
    public final ConcurrentHashMap f70173a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: b */
    public final ConcurrentHashMap f70174b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a */
    public static C19023b m77905a() {
        if (f70172c == null) {
            synchronized (C19023b.class) {
                try {
                    if (f70172c == null) {
                        f70172c = new C19023b();
                    }
                } finally {
                }
            }
        }
        return f70172c;
    }

    /* JADX INFO: renamed from: a */
    public final C18078g m77906a(String str) {
        C18078g c18078g = (C18078g) this.f70174b.get(str);
        if (c18078g == null) {
            synchronized (this.f70174b) {
                if (c18078g == null) {
                    try {
                        c18078g = new C18078g();
                        this.f70174b.put(str, c18078g);
                    } finally {
                    }
                }
            }
        }
        return c18078g;
    }
}
