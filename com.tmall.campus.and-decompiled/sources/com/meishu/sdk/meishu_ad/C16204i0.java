package com.meishu.sdk.meishu_ad;

import com.meishu.sdk.meishu_ad.InterfaceC16223n0;
import com.meishu.sdk.meishu_ad.nativ.C16231d;
import com.meishu.sdk.meishu_ad.nativ.C16233f;
import com.meishu.sdk.meishu_ad.nativ.InterfaceC16228a;
import com.meishu.sdk.meishu_ad.nativ.NormalMediaView;
import java.util.List;

/* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.i0 */
/* JADX INFO: compiled from: AdNative.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16204i0 implements InterfaceC16223n0.c {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C16233f f60539a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f60540b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ List f60541c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC16228a f60542d;

    public C16204i0(C16233f c16233f, boolean z, List list, InterfaceC16228a interfaceC16228a) {
        this.f60539a = c16233f;
        this.f60540b = z;
        this.f60541c = list;
        this.f60542d = interfaceC16228a;
    }

    @Override // com.meishu.sdk.meishu_ad.InterfaceC16223n0.c
    public void onLoaded(InterfaceC16223n0 interfaceC16223n0) {
        C16231d c16231d = new C16231d(this.f60539a);
        C16233f c16233f = this.f60539a;
        c16231d.f60673e = c16233f.title;
        c16233f.getCid();
        C16233f c16233f2 = this.f60539a;
        c16231d.f60674f = c16233f2.desc;
        c16231d.f60670b = c16233f2.getAdPatternType();
        C16233f c16233f3 = this.f60539a;
        c16231d.f60671c = c16233f3.iconUrl;
        c16231d.f60672d = c16233f3.getImageUrls();
        c16231d.f60676h = interfaceC16223n0;
        c16231d.f60675g = this.f60540b;
        this.f60541c.add(c16231d);
        ((NormalMediaView) interfaceC16223n0).setMsAd(c16231d);
        InterfaceC16228a interfaceC16228a = this.f60542d;
        if (interfaceC16228a != null) {
            interfaceC16228a.onADLoaded(this.f60541c);
        }
    }
}
