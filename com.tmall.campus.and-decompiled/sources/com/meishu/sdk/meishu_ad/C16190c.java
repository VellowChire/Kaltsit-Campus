package com.meishu.sdk.meishu_ad;

import com.meishu.sdk.meishu_ad.nativ.InterfaceC16228a;
import com.meishu.sdk.meishu_ad.nativ.InterfaceC16229b;
import java.util.List;

/* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.c */
/* JADX INFO: compiled from: AdNative.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16190c implements InterfaceC16228a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C16195e f60497a;

    public C16190c(C16195e c16195e) {
        this.f60497a = c16195e;
    }

    @Override // com.meishu.sdk.meishu_ad.InterfaceC16221m0
    public void onADExposure() {
    }

    @Override // com.meishu.sdk.meishu_ad.InterfaceC16221m0
    public /* bridge */ /* synthetic */ void onADLoaded(List<InterfaceC16229b> list) {
    }

    @Override // com.meishu.sdk.meishu_ad.InterfaceC16221m0
    public void onAdRenderFail(String str, int i) {
        C16195e c16195e = this.f60497a;
        c16195e.f60517f.m72164a(c16195e.f60512a, str, Integer.valueOf(i));
    }
}
