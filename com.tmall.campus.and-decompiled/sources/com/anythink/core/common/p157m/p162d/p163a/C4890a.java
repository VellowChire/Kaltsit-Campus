package com.anythink.core.common.p157m.p162d.p163a;

import com.anythink.core.common.p157m.p162d.AbstractC4898f;

/* JADX INFO: renamed from: com.anythink.core.common.m.d.a.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4890a extends AbstractC4893d {

    /* JADX INFO: renamed from: a */
    private static final String f15043a = "a";

    /* JADX INFO: renamed from: c */
    private static final int f15044c = 1;

    @Override // com.anythink.core.common.p157m.p162d.p163a.AbstractC4893d
    /* JADX INFO: renamed from: a */
    public final synchronized void mo11738a(AbstractC4898f abstractC4898f, AbstractC4898f.a aVar) {
        int iM11747a = m11747a(this.f15050b.getInputStream());
        if (iM11747a != 1) {
            throw new Exception("Response Error Code:".concat(String.valueOf(iM11747a)));
        }
        if (aVar != null) {
            aVar.mo11755a(abstractC4898f);
        }
    }
}
