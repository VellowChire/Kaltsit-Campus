package com.anythink.core.common.p157m.p162d;

import android.text.TextUtils;

/* JADX INFO: renamed from: com.anythink.core.common.m.d.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C4897e extends AbstractC4898f {

    /* JADX INFO: renamed from: a */
    String f15067a;

    /* JADX INFO: renamed from: c */
    int f15069c;

    /* JADX INFO: renamed from: n */
    private final String f15070n = C4897e.class.getSimpleName();

    /* JADX INFO: renamed from: b */
    boolean f15068b = true;

    @Override // com.anythink.core.common.p157m.p162d.AbstractC4898f
    /* JADX INFO: renamed from: b */
    public final int mo11733b() {
        return 3;
    }

    @Override // com.anythink.core.common.p157m.p162d.AbstractC4898f
    /* JADX INFO: renamed from: e */
    public final void mo11736e() {
    }

    private C4897e(String str, int i) {
        this.f15069c = 1;
        this.f15067a = str;
        if (i == 1000) {
            this.f15069c = 1;
        } else if (i == 1001) {
            this.f15069c = 2;
        }
    }

    @Override // com.anythink.core.common.p157m.p162d.AbstractC4898f
    /* JADX INFO: renamed from: a */
    public final int mo11732a() {
        return this.f15069c;
    }

    @Override // com.anythink.core.common.p157m.p162d.AbstractC4898f
    /* JADX INFO: renamed from: c */
    public final byte[] mo11734c() {
        if (!TextUtils.isEmpty(this.f15067a)) {
            return AbstractC4898f.m11759a(this.f15067a);
        }
        return new byte[0];
    }

    @Override // com.anythink.core.common.p157m.p162d.AbstractC4898f
    /* JADX INFO: renamed from: d */
    public final boolean mo11735d() {
        return this.f15068b;
    }
}
