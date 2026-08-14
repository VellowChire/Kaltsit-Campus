package com.meishu.sdk.platform.p1179ms.reward;

import android.text.TextUtils;
import com.meishu.sdk.activity.MeishuRewardVideoPlayerActivity;
import com.meishu.sdk.core.loader.IAdLoadListener;
import com.meishu.sdk.core.p1175ad.AdSlot;
import com.meishu.sdk.core.p1175ad.AdType;
import com.meishu.sdk.core.utils.C16062a;
import com.meishu.sdk.core.utils.C16063a0;
import com.meishu.sdk.core.utils.C16087i;
import com.meishu.sdk.core.utils.C16088i0;
import com.meishu.sdk.core.utils.C16127v0;
import com.meishu.sdk.core.utils.LogUtil;
import com.meishu.sdk.meishu_ad.nativ.C16233f;
import com.meishu.sdk.meishu_ad.nativ.InterfaceC16228a;
import com.meishu.sdk.meishu_ad.nativ.InterfaceC16229b;
import com.meishu.sdk.platform.p1179ms.AbstractC16477g;
import com.meishu.sdk.platform.p1179ms.C16460a;
import com.meishu.sdk.platform.p1179ms.C16466d;
import java.util.List;

/* JADX INFO: renamed from: com.meishu.sdk.platform.ms.reward.a */
/* JADX INFO: compiled from: AdListenerAdapter.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC16505a implements InterfaceC16228a {

    /* JADX INFO: renamed from: a */
    public IAdLoadListener f61400a;

    /* JADX INFO: renamed from: b */
    public AbstractC16477g f61401b;

    /* JADX INFO: renamed from: c */
    public C16233f f61402c;

    /* JADX INFO: renamed from: d */
    public boolean f61403d;

    /* JADX INFO: renamed from: e */
    public Boolean f61404e;

    /* JADX INFO: renamed from: f */
    public C16460a f61405f;

    public AbstractC16505a(AbstractC16477g abstractC16477g, IAdLoadListener iAdLoadListener, C16233f c16233f) {
        this.f61401b = abstractC16477g;
        this.f61400a = iAdLoadListener;
        this.f61402c = c16233f;
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [com.meishu.sdk.core.loader.c] */
    @Override // com.meishu.sdk.meishu_ad.InterfaceC16221m0
    public void onADExposure() {
        try {
            if (C16062a.m71811a((AdSlot) this.f61402c)) {
                LogUtil.dev("AdListenerAdapter", "has exp. return");
                return;
            }
            if (this.f61403d) {
                return;
            }
            this.f61403d = true;
            this.f61402c.setHasExposed(true);
            C16127v0.m71994a(this.f61401b.getAdLoader().getPosId(), 3);
            String[] monitorUrl = this.f61401b.f61198a.getMonitorUrl();
            C16088i0.m71909a(monitorUrl);
            if (monitorUrl != null) {
                LogUtil.m71801d("AdListenerAdapter", "send onAdExposure");
                for (String str : monitorUrl) {
                    if (!TextUtils.isEmpty(str)) {
                        C16063a0.m71815a(this.f61401b.getContext(), C16088i0.m71902a(C16088i0.m71904a(str, this.f61402c.getAct_type(), this.f61401b instanceof C16506b ? AdType.REWARD : AdType.FULL_SCREEN_VIDEO)), new C16087i());
                    }
                }
            }
            IAdLoadListener iAdLoadListener = this.f61400a;
            if (iAdLoadListener != null) {
                iAdLoadListener.onAdExposure();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.meishu.sdk.meishu_ad.InterfaceC16221m0
    public void onADLoaded(List<InterfaceC16229b> list) {
        List<InterfaceC16229b> list2 = list;
        try {
            if (this.f61400a == null || list2 == null || list2.isEmpty()) {
                return;
            }
            C16460a c16460a = new C16460a(this.f61401b, list2.get(0), this.f61402c, this);
            this.f61405f = c16460a;
            this.f61400a.onAdReady(c16460a);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.meishu.sdk.meishu_ad.InterfaceC16221m0
    public void onAdRenderFail(String str, int i) {
        try {
            this.f61404e = Boolean.TRUE;
            if (this.f61401b.f61198a.getErrorUrl() != null) {
                C16063a0.m71819a(this.f61401b.f61198a.getErrorUrl()[0], Integer.valueOf(i), str);
            }
            C16460a c16460a = this.f61405f;
            if (c16460a != null) {
                MeishuRewardVideoPlayerActivity.clearRewardMediaView();
                c16460a.f61140a = null;
            }
            try {
                MeishuRewardVideoPlayerActivity.clearRewardMediaView();
            } catch (Throwable th) {
                th.printStackTrace();
            }
            IAdLoadListener iAdLoadListener = this.f61400a;
            if (iAdLoadListener != null) {
                iAdLoadListener.onAdPlatformError(new C16466d(str, Integer.valueOf(i)));
                this.f61400a.onAdRenderFail(str, i);
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }
}
