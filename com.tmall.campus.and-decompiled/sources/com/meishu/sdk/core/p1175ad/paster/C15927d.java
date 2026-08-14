package com.meishu.sdk.core.p1175ad.paster;

import com.meishu.sdk.core.loader.C15974b;
import com.meishu.sdk.core.loader.InterfaceC15986d;

/* JADX INFO: renamed from: com.meishu.sdk.core.ad.paster.d */
/* JADX INFO: compiled from: PasterAdListenerProxy.java */
/* JADX INFO: loaded from: classes5.dex */
public class C15927d extends C15974b<PasterAd, InterfaceC15925b> implements InterfaceC15925b {
    public C15927d(InterfaceC15986d interfaceC15986d, InterfaceC15925b interfaceC15925b) {
        super(interfaceC15986d, interfaceC15925b);
    }

    @Override // com.meishu.sdk.core.p1175ad.paster.InterfaceC15925b
    public void onVideoComplete() {
        ((InterfaceC15925b) this.f59880b).onVideoComplete();
    }

    @Override // com.meishu.sdk.core.p1175ad.paster.InterfaceC15925b
    public void onVideoError() {
        ((InterfaceC15925b) this.f59880b).onVideoError();
    }

    @Override // com.meishu.sdk.core.p1175ad.paster.InterfaceC15925b
    public void onVideoLoaded() {
        ((InterfaceC15925b) this.f59880b).onVideoLoaded();
    }
}
