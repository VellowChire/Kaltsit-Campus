package com.baidu.mobads.sdk.internal;

import com.baidu.mobads.sdk.internal.C5750cb;

/* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.ac */
/* JADX INFO: loaded from: classes2.dex */
class C5696ac implements C5750cb.c {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ C5694aa f21021a;

    public C5696ac(C5694aa c5694aa) {
        this.f21021a = c5694aa;
    }

    @Override // com.baidu.mobads.sdk.internal.C5750cb.c
    /* JADX INFO: renamed from: a */
    public void mo17907a(boolean z) {
        if (z) {
            try {
                C5750cb c5750cb = C5797h.f21635a;
                if (c5750cb != null) {
                    this.f21021a.f21009b = c5750cb.m18380i();
                    if (this.f21021a.f21009b != null) {
                        this.f21021a.m17901k();
                        return;
                    }
                }
            } catch (Exception unused) {
                this.f21021a.m17894a("加载dex异常");
                return;
            }
        }
        C5797h.f21635a = null;
        this.f21021a.m17894a("加载dex失败");
    }
}
