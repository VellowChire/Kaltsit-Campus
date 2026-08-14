package com.baidu.mobads.sdk.internal;

import com.baidu.mobads.sdk.internal.C5694aa;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.s */
/* JADX INFO: loaded from: classes2.dex */
public class C5808s {

    /* JADX INFO: renamed from: a */
    private static volatile C5808s f21696a;

    /* JADX INFO: renamed from: b */
    private List<C5694aa.a> f21697b = new CopyOnWriteArrayList();

    private C5808s() {
    }

    /* JADX INFO: renamed from: a */
    public static C5808s m18602a() {
        if (f21696a == null) {
            synchronized (C5808s.class) {
                try {
                    if (f21696a == null) {
                        f21696a = new C5808s();
                    }
                } finally {
                }
            }
        }
        return f21696a;
    }

    /* JADX INFO: renamed from: a */
    public void m18605a(C5694aa.a aVar) {
        if (aVar == null || this.f21697b.contains(aVar)) {
            return;
        }
        this.f21697b.add(aVar);
    }

    /* JADX INFO: renamed from: a */
    public void m18604a(int i) {
        for (C5694aa.a aVar : this.f21697b) {
            if (i == 1) {
                aVar.onSuccess();
            } else if (i == 2) {
                aVar.onFailure();
            }
            m18603b(aVar);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m18603b(C5694aa.a aVar) {
        if (this.f21697b.contains(aVar)) {
            this.f21697b.remove(aVar);
        }
    }
}
