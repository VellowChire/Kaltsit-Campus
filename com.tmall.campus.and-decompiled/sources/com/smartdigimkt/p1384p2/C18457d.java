package com.smartdigimkt.p1384p2;

import com.smartdigimkt.p1338h4.InterfaceC18021b;
import com.smartdigimkt.sdk.api.AdError;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.smartdigimkt.p2.d */
/* JADX INFO: loaded from: classes6.dex */
public final class C18457d implements InterfaceC18021b {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C18459f f68237a;

    public C18457d(C18459f c18459f) {
        this.f68237a = c18459f;
    }

    @Override // com.smartdigimkt.p1338h4.InterfaceC18021b
    /* JADX INFO: renamed from: a */
    public final void mo76494a(int i) {
    }

    @Override // com.smartdigimkt.p1338h4.InterfaceC18021b
    /* JADX INFO: renamed from: a */
    public final void mo76495a(int i, Object obj) {
        if (obj == null || !(obj instanceof String)) {
            this.f68237a.f68239b.mo77429a(-1, "Invalid ad response: onLoadFinish but empty result");
        } else {
            this.f68237a.m77431a(obj.toString());
        }
    }

    @Override // com.smartdigimkt.p1338h4.InterfaceC18021b
    /* JADX INFO: renamed from: a */
    public final void mo76496a(int i, String str, AdError adError) {
        C18459f c18459f = this.f68237a;
        String str2 = str + SymbolExpUtil.SYMBOL_COMMA + adError.toString();
        c18459f.f68239b.mo77429a(-1, "Invalid ad response: " + str2);
    }
}
