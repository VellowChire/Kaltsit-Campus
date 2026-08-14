package com.anythink.core.common.p164n.p166b.p167a.p169b;

import com.anythink.core.common.p164n.p166b.C5006ah;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: renamed from: com.anythink.core.common.n.b.a.b.g */
/* JADX INFO: loaded from: classes2.dex */
final class C4951g {

    /* JADX INFO: renamed from: a */
    private final Set<C5006ah> f15634a = new LinkedHashSet();

    /* JADX INFO: renamed from: a */
    public final synchronized void m12030a(C5006ah c5006ah) {
        this.f15634a.add(c5006ah);
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m12031b(C5006ah c5006ah) {
        this.f15634a.remove(c5006ah);
    }

    /* JADX INFO: renamed from: c */
    public final synchronized boolean m12032c(C5006ah c5006ah) {
        return this.f15634a.contains(c5006ah);
    }
}
