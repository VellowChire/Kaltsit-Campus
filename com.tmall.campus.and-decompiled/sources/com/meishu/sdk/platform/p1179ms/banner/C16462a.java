package com.meishu.sdk.platform.p1179ms.banner;

import android.text.TextUtils;
import android.view.View;
import com.meishu.sdk.core.loader.C15973a;
import com.meishu.sdk.core.p1175ad.AdType;
import com.meishu.sdk.core.p1175ad.banner.InterfaceC15905b;
import com.meishu.sdk.core.safe.RunnableC16036l;
import com.meishu.sdk.core.utils.C16063a0;
import com.meishu.sdk.core.utils.C16088i0;
import com.meishu.sdk.core.utils.C16127v0;
import com.meishu.sdk.core.utils.LogUtil;
import com.meishu.sdk.core.view.TouchAdContainer;
import com.meishu.sdk.core.view.TouchPositionListener;
import com.meishu.sdk.meishu_ad.banner.C16188a;
import com.meishu.sdk.meishu_ad.banner.InterfaceC16189b;
import com.meishu.sdk.platform.p1179ms.C16466d;

/* JADX INFO: renamed from: com.meishu.sdk.platform.ms.banner.a */
/* JADX INFO: compiled from: BannerAdListenerAdapter.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16462a implements InterfaceC16189b {

    /* JADX INFO: renamed from: a */
    public InterfaceC15905b f61160a;

    /* JADX INFO: renamed from: b */
    public C16463b f61161b;

    /* JADX INFO: renamed from: c */
    public volatile boolean f61162c;

    /* JADX INFO: renamed from: d */
    public View f61163d;

    /* JADX INFO: renamed from: com.meishu.sdk.platform.ms.banner.a$a */
    /* JADX INFO: compiled from: BannerAdListenerAdapter.java */
    public class a extends RunnableC16036l {
        public a() {
        }

        @Override // com.meishu.sdk.core.safe.RunnableC16036l
        public void safeRun() {
            C16127v0.m71994a(((C16188a) C16462a.this.f61161b.f61198a).getPosId(), 3);
            String[] monitorUrl = ((C16188a) C16462a.this.f61161b.f61198a).getMonitorUrl();
            C16088i0.m71911a(monitorUrl, C16462a.this.f61163d, (View) null);
            if (monitorUrl != null) {
                LogUtil.m71801d("BannerAdListenerAdapter", "send onAdExposure");
                for (String str : monitorUrl) {
                    if (!TextUtils.isEmpty(str)) {
                        int act_type = ((C16188a) C16462a.this.f61161b.f61198a).getAct_type();
                        if ((act_type & 2) == 2) {
                            act_type = (act_type - 2) | 1;
                        }
                        C15973a.m71710a(C16462a.this.f61161b.getContext(), C16088i0.m71902a(C16088i0.m71903a(C16088i0.m71904a(str, act_type, AdType.BANNER), C16462a.this.f61163d.getWidth(), C16462a.this.f61163d.getHeight())));
                    }
                }
            }
            C16462a.this.f61160a.onAdExposure();
            C16462a.this.f61162c = true;
        }
    }

    public C16462a(C16463b c16463b, InterfaceC15905b interfaceC15905b) {
        this.f61161b = c16463b;
        this.f61160a = interfaceC15905b;
    }

    @Override // com.meishu.sdk.meishu_ad.InterfaceC16221m0
    public void onADExposure() {
        View view;
        if (this.f61162c || (view = this.f61163d) == null) {
            return;
        }
        view.post(new a());
    }

    @Override // com.meishu.sdk.meishu_ad.InterfaceC16221m0
    public void onADLoaded(C16464c c16464c) {
        C16464c c16464c2 = c16464c;
        this.f61163d = c16464c2.getAdView();
        TouchAdContainer touchAdContainer = new TouchAdContainer(this.f61163d.getContext());
        touchAdContainer.setTouchPositionListener(new TouchPositionListener(c16464c2));
        touchAdContainer.addView(this.f61163d);
        this.f61163d = touchAdContainer;
        c16464c2.setAdView(touchAdContainer);
        this.f61160a.onAdReady(c16464c2);
    }

    @Override // com.meishu.sdk.meishu_ad.InterfaceC16221m0
    public void onAdRenderFail(String str, int i) {
        if (((C16188a) this.f61161b.f61198a).getErrorUrl() != null) {
            C16063a0.m71819a(((C16188a) this.f61161b.f61198a).getErrorUrl()[0], Integer.valueOf(i), str);
        }
        InterfaceC15905b interfaceC15905b = this.f61160a;
        if (interfaceC15905b != null) {
            interfaceC15905b.onAdPlatformError(new C16466d(str, Integer.valueOf(i)));
            this.f61160a.onAdRenderFail(str, i);
        }
    }
}
