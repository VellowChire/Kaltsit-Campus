package com.meishu.sdk.meishu_ad;

import com.meishu.sdk.core.exception.ErrorCodeUtil;
import com.meishu.sdk.core.safe.C16038n;
import com.meishu.sdk.core.safe.RunnableC16036l;
import com.meishu.sdk.core.utils.C16110p1;
import com.meishu.sdk.core.utils.SdkHandler;
import com.meishu.sdk.meishu_ad.splash.C16265d;
import com.meishu.sdk.meishu_ad.splash.InterfaceC16262a;
import com.meishu.sdk.platform.p1179ms.splash.C16516g;

/* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.h0 */
/* JADX INFO: compiled from: AdNative.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16202h0 extends C16038n {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC16262a f60531a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C16265d f60532b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C16276v f60533c;

    /* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.h0$a */
    /* JADX INFO: compiled from: AdNative.java */
    public class a extends RunnableC16036l {
        public a() {
        }

        @Override // com.meishu.sdk.core.safe.RunnableC16036l
        public void safeRun() {
            try {
                if (((C16516g) C16202h0.this.f60531a).f61478e) {
                    return;
                }
                C16202h0 c16202h0 = C16202h0.this;
                if (c16202h0.f60533c.f60885s) {
                    return;
                }
                C16110p1.m71954b(c16202h0.f60532b.getEventUrl(), ErrorCodeUtil.RES_LOAD_ERROR.intValue(), "load res error timeout no exposure,cid=" + C16202h0.this.f60532b.getCid());
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    public C16202h0(C16276v c16276v, InterfaceC16262a interfaceC16262a, C16265d c16265d) {
        this.f60533c = c16276v;
        this.f60531a = interfaceC16262a;
        this.f60532b = c16265d;
    }

    @Override // com.meishu.sdk.core.safe.C16038n
    /* JADX INFO: renamed from: a */
    public void mo71784a() {
        cancel();
        SdkHandler.getInstance().runOnUiThread(new a());
    }
}
