package com.meishu.sdk.meishu_ad.nativ;

import android.view.View;
import android.view.ViewGroup;
import com.meishu.sdk.core.safe.ViewOnClickListenerC16039o;
import com.meishu.sdk.core.utils.C16078f;
import com.meishu.sdk.core.utils.C16088i0;
import com.meishu.sdk.core.utils.LogUtil;
import com.meishu.sdk.platform.p1179ms.InterfaceC16465c;
import com.meishu.sdk.platform.p1179ms.recycler.C16487d;

/* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.nativ.c */
/* JADX INFO: compiled from: NativeAdDataImpl.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16230c extends ViewOnClickListenerC16039o {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ViewGroup f60666a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C16487d f60667b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C16231d f60668c;

    public C16230c(C16231d c16231d, ViewGroup viewGroup, C16487d c16487d) {
        this.f60668c = c16231d;
        this.f60666a = viewGroup;
        this.f60667b = c16487d;
    }

    @Override // com.meishu.sdk.core.safe.ViewOnClickListenerC16039o
    public void safeOnClick(View view) {
        C16233f c16233f = this.f60668c.f60677i;
        if (c16233f == null || !c16233f.f60684B) {
            LogUtil.dev("NativeAdDataImpl", "is`not FeedAdExposure");
            return;
        }
        if (this.f60666a != null) {
            for (int i = 0; i < this.f60668c.f60677i.getClickUrl().length; i++) {
                try {
                    int width = this.f60666a.getWidth();
                    int height = this.f60666a.getHeight();
                    if (width > 0 && height > 0) {
                        this.f60668c.f60677i.getClickUrl()[i] = C16088i0.m71903a(this.f60668c.f60677i.getClickUrl()[i], width, height);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
        C16487d c16487d = this.f60667b;
        c16487d.getClass();
        try {
            if (c16487d.f61230a != null && c16487d.f61231b.mo72070a().getCbc() == 0) {
                c16487d.f61230a.onAdClicked();
            }
            c16487d.f61231b.mo72070a().setClkActType(1);
            C16078f.m71862a((InterfaceC16465c) c16487d.f61231b, true);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
