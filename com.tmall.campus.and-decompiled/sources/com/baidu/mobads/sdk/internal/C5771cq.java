package com.baidu.mobads.sdk.internal;

import android.text.TextUtils;

/* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.cq */
/* JADX INFO: loaded from: classes2.dex */
class C5771cq extends AbstractRunnableC5799j {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ C5770cp f21507b;

    public C5771cq(C5770cp c5770cp) {
        this.f21507b = c5770cp;
    }

    @Override // com.baidu.mobads.sdk.internal.AbstractRunnableC5799j
    /* JADX INFO: renamed from: i */
    public Object mo17993i() {
        try {
            String strM18406a = this.f21507b.m18406a("key_crash_trace");
            String strM18406a2 = this.f21507b.m18406a("key_crash_ad");
            if (TextUtils.isEmpty(strM18406a)) {
                return null;
            }
            C5761cm c5761cmM18386a = C5761cm.m18386a();
            c5761cmM18386a.m18392a(this.f21507b.f21505n);
            c5761cmM18386a.m18393a(this.f21507b.m18406a("key_crash_source"), strM18406a, strM18406a2);
            this.f21507b.m18413g();
            return null;
        } catch (Exception e) {
            C5743bv.m18291a().m18296a(e);
            return null;
        }
    }
}
