package com.smartdigimkt.p1329g1;

import com.anythink.core.common.inner.p124b.C4691b;
import com.smartdigimkt.p1308d0.C17633f;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.C18073b;
import com.smartdigimkt.p1384p2.InterfaceC18463j;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.smartdigimkt.g1.e */
/* JADX INFO: loaded from: classes6.dex */
public final class C17940e implements InterfaceC18463j {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C18016a f66433a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC17943h f66434b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C18073b f66435c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C17944i f66436d;

    public C17940e(C17944i c17944i, C18016a c18016a, InterfaceC17943h interfaceC17943h, C18073b c18073b) {
        this.f66436d = c17944i;
        this.f66433a = c18016a;
        this.f66434b = interfaceC17943h;
        this.f66435c = c18073b;
    }

    @Override // com.smartdigimkt.p1384p2.InterfaceC18463j
    /* JADX INFO: renamed from: a */
    public final void mo76920a(C18073b c18073b) {
        this.f66436d.m76929a(c18073b, this.f66433a, this.f66434b);
    }

    @Override // com.smartdigimkt.p1384p2.InterfaceC18463j
    /* JADX INFO: renamed from: a */
    public final void mo76921a(String str, String str2) {
        this.f66434b.mo76827a(this.f66435c, new C17633f(C4691b.f13862q, "[" + str + SymbolExpUtil.SYMBOL_COMMA + str2 + "]"));
    }
}
