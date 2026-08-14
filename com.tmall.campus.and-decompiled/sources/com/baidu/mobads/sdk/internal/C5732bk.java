package com.baidu.mobads.sdk.internal;

import com.baidu.mobads.sdk.internal.C5694aa;

/* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.bk */
/* JADX INFO: loaded from: classes2.dex */
class C5732bk implements C5694aa.a {

    /* JADX INFO: renamed from: c */
    final /* synthetic */ AbstractC5731bj f21286c;

    public C5732bk(AbstractC5731bj abstractC5731bj) {
        this.f21286c = abstractC5731bj;
    }

    @Override // com.baidu.mobads.sdk.internal.C5694aa.a
    public void onSuccess() {
        this.f21286c.f21276k.m18294a(AbstractC5731bj.f21267b, "AbstractProdTemplate,load-dex请求，回调成功");
        this.f21286c.mo18210h();
    }

    @Override // com.baidu.mobads.sdk.internal.C5694aa.a
    public void onFailure() {
        this.f21286c.f21276k.m18294a(AbstractC5731bj.f21267b, "AbstractProdTemplate,load-dex请求，回调失败");
        this.f21286c.m18214i();
    }
}
