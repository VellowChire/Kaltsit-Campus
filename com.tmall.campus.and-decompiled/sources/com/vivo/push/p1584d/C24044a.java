package com.vivo.push.p1584d;

import java.util.ArrayList;

/* JADX INFO: renamed from: com.vivo.push.d.a */
/* JADX INFO: compiled from: TestManager.java */
/* JADX INFO: loaded from: classes8.dex */
public class C24044a {

    /* JADX INFO: renamed from: a */
    private static String[] f75719a = {"com.vivo.pushservice", "com.vivo.pushdemo.test", "com.vivo.sdk.test", "com.vivo.hybrid"};

    /* JADX INFO: renamed from: c */
    private static volatile C24044a f75720c = null;

    /* JADX INFO: renamed from: b */
    private ArrayList<String> f75721b;

    /* JADX INFO: renamed from: a */
    public static C24044a m83493a() {
        if (f75720c == null) {
            synchronized (C24044a.class) {
                try {
                    if (f75720c == null) {
                        f75720c = new C24044a();
                    }
                } finally {
                }
            }
        }
        return f75720c;
    }

    private C24044a() {
        this.f75721b = null;
        this.f75721b = new ArrayList<>();
    }

    /* JADX INFO: renamed from: b */
    public final ArrayList<String> m83494b() {
        return new ArrayList<>(this.f75721b);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m83495c() {
        ArrayList<String> arrayList = this.f75721b;
        return (arrayList == null || arrayList.size() == 0) ? false : true;
    }
}
