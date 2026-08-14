package com.anythink.core.common.p164n.p166b.p167a.p170c;

import com.anythink.core.common.p164n.p166b.AbstractC5005ag;
import com.anythink.core.common.p164n.p166b.C5032x;
import com.anythink.core.common.p164n.p179c.InterfaceC5039e;

/* JADX INFO: renamed from: com.anythink.core.common.n.b.a.c.h */
/* JADX INFO: loaded from: classes2.dex */
public final class C4963h extends AbstractC5005ag {

    /* JADX INFO: renamed from: a */
    private final String f15698a;

    /* JADX INFO: renamed from: b */
    private final long f15699b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC5039e f15700c;

    public C4963h(String str, long j, InterfaceC5039e interfaceC5039e) {
        this.f15698a = str;
        this.f15699b = j;
        this.f15700c = interfaceC5039e;
    }

    @Override // com.anythink.core.common.p164n.p166b.AbstractC5005ag
    /* JADX INFO: renamed from: a */
    public final C5032x mo12158a() {
        String str = this.f15698a;
        if (str != null) {
            return C5032x.m12926b(str);
        }
        return null;
    }

    @Override // com.anythink.core.common.p164n.p166b.AbstractC5005ag
    /* JADX INFO: renamed from: b */
    public final long mo12159b() {
        return this.f15699b;
    }

    @Override // com.anythink.core.common.p164n.p166b.AbstractC5005ag
    /* JADX INFO: renamed from: c */
    public final InterfaceC5039e mo12160c() {
        return this.f15700c;
    }
}
