package com.meishu.sdk.meishu_ad.banner;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import com.meishu.sdk.activity.C15897a;
import com.meishu.sdk.core.utils.LogUtil;
import com.meishu.sdk.platform.p1179ms.banner.C16462a;
import com.meishu.sdk.platform.p1179ms.banner.C16464c;

/* JADX INFO: loaded from: classes5.dex */
public class MeishuBannerRootView extends RelativeLayout {

    /* JADX INFO: renamed from: a */
    public InterfaceC16189b f60493a;

    /* JADX INFO: renamed from: b */
    public C16464c f60494b;

    /* JADX INFO: renamed from: c */
    public boolean f60495c;

    public MeishuBannerRootView(Context context) {
        super(context);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        LogUtil.m71801d("MeishuBannerRootView", "onVisibilityChanged: " + i + ", isShown: " + isShown() + ", isAdExposured: " + this.f60495c);
        if (!this.f60495c && i == 0 && isShown()) {
            this.f60495c = true;
            StringBuilder sbM71655a = C15897a.m71655a("adListener is not null: ");
            sbM71655a.append(this.f60493a != null);
            LogUtil.m71801d("MeishuBannerRootView", sbM71655a.toString());
            if (this.f60493a != null) {
                LogUtil.m71801d("MeishuBannerRootView", "send onADExposure");
                ((C16462a) this.f60493a).onADExposure();
            }
            C16464c c16464c = this.f60494b;
            if (c16464c == null || c16464c.getInteractionListener() == null) {
                return;
            }
            this.f60494b.getInteractionListener().onAdExposure();
        }
    }

    public void setAdListener(InterfaceC16189b interfaceC16189b) {
        this.f60493a = interfaceC16189b;
    }

    public void setBannerAd(C16464c c16464c) {
        this.f60494b = c16464c;
    }

    public MeishuBannerRootView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public MeishuBannerRootView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
