package com.hihonor.push.sdk;

import java.util.List;

/* JADX INFO: renamed from: com.hihonor.push.sdk.r */
/* JADX INFO: loaded from: classes4.dex */
public class C12416r implements InterfaceC12403k0<List<HonorPushDataMsg>> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ HonorPushCallback f52716a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C12418s f52717b;

    public C12416r(C12418s c12418s, HonorPushCallback honorPushCallback) {
        this.f52717b = c12418s;
        this.f52716a = honorPushCallback;
    }

    @Override // com.hihonor.push.sdk.InterfaceC12403k0
    /* JADX INFO: renamed from: a */
    public void mo56018a(C12375a1 c12375a1) {
        if (!c12375a1.m56025e()) {
            C12418s.m56068a(this.f52717b, this.f52716a, -1, c12375a1.m56022b().toString());
            return;
        }
        C12418s c12418s = this.f52717b;
        HonorPushCallback honorPushCallback = this.f52716a;
        Object objM56023c = c12375a1.m56023c();
        c12418s.getClass();
        C12378b1.m56043a(new RunnableC12420t(c12418s, honorPushCallback, objM56023c));
    }
}
